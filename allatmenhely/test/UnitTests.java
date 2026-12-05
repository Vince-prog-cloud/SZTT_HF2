import static org.junit.jupiter.api.Assertions.*;

import Core.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.AnimalService;

public class UnitTests {
    private ShelterData data;
    private AnimalService animalService;

    @BeforeEach
    void setUp() {
        data = new ShelterData();
        data.getSectors().add(new Sector(1, "A szektor", true));
        data.getKennels().add(new Kennel(1, 1, "kutya", 1, true));
        data.getKennels().add(new Kennel(2, 1, "macska", 2, true));
        data.getKennels().add(new Kennel(3, 1, "kutya", 2, false));

        animalService = new AnimalService(data);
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
}