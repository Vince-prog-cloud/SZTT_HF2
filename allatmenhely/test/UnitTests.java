import static org.junit.jupiter.api.Assertions.*;

import Core.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.Duration;
import service.AnimalService;
import service.InfrastructureService;

public class UnitTests {
    private ShelterData data;
    private AnimalService animalService;
    private InfrastructureService infra;

    @BeforeEach
    void setUp() {
        data = new ShelterData();
        data.getSectors().add(new Sector(1, "A szektor", true));
        data.getKennels().add(new Kennel(1, 1, "kutya", 1, true));
        data.getKennels().add(new Kennel(2, 1, "macska", 2, true));
        data.getKennels().add(new Kennel(3, 1, "kutya", 2, false));

        animalService = new AnimalService(data);
        infra = new InfrastructureService(data);
    }

    @Test
    void placeAnimalInValidKennel_UpdateKennelId() {
        Animal dog = new Animal(1, "Bodri", "kutya", "keverék", 3, "kan",
                "2026-01-10", null, null);
        data.getAnimals().add(dog);

        animalService.placeAnimalInKennel(1, 1);

        assertEquals(1, dog.getKennelId());
    }

    @Test
    void placeDogInCatKennel_ThrowException() {
        Animal dog = new Animal(1, "Bodri", "kutya", "keverék", 3, "kan",
                "2026-01-10", null, null);
        data.getAnimals().add(dog);

        assertThrows(IllegalArgumentException.class, () -> {
            animalService.placeAnimalInKennel(1, 2);
        });
    }

    @Test
    void placeAnimalInInactiveKennel_ThrowException() {
        Animal dog = new Animal(1, "Bodri", "kutya", "keverék", 3, "kan",
                "2026-01-10", null, null);
        data.getAnimals().add(dog);

        assertThrows(IllegalArgumentException.class, () -> {
            animalService.placeAnimalInKennel(1, 3);
        });
    }

    @Test
    void placeAnimalInFullKennel_ThrowException() {
        Animal dog1 = new Animal(1, "Bodri", "kutya", "keverék", 3, "kan",
                "2026-01-10", 1, null);
        Animal dog2 = new Animal(2, "Morzsi", "kutya", "keverék", 4, "kan",
                "2026-01-11", 1, null);
        data.getAnimals().add(dog1);
        data.getAnimals().add(dog2);

        Animal dog3 = new Animal(3, "Pötyi", "kutya", "keverék", 2, "nőstény",
                "2026-01-12", 1, null);
        data.getAnimals().add(dog3);

        assertThrows(IllegalArgumentException.class, () -> {
            animalService.placeAnimalInKennel(3, 1);
        });
    }

    @Test 
    void tooBigCapacity_ThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            for (int i = 0; i < 11; i++) {
                infra.addKennel(1, i + 4, "kutya", 5);
            }
        });
    }

    @Test
    void loadTest_CreateManySectorsAndKennels() {
        ShelterData data = new ShelterData();
        InfrastructureService infra = new InfrastructureService(data);

        assertTimeout(Duration.ofSeconds(3), () -> {
            int kennelId = 1;
            for (int s = 1; s <= 5000; s++) {
                Sector sector = infra.addSector("Szektor " + s);
                for (int k = 1; k <= 10; k++) {
                    infra.addKennel(sector.getId(), kennelId++, "kutya", 5);
                }
            }
        });

        assertEquals(5000, infra.getAllSectors().size());
        assertEquals(50000, infra.getAllKennels().size());
    }
}