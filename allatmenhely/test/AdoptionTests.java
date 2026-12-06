import static org.junit.jupiter.api.Assertions.*;

import Core.*;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.AdoptionService;
import service.AnimalService;
import service.HealthRecordService;
import service.ProbationService;
import service.StatisticsService;

/**
 * Az örökbefogadási folyamat, a próbaidő, az egészségügyi bejegyzések
 * és a statisztikák unit tesztjei
 */
public class AdoptionTests {
    private ShelterData data;
    private AnimalService animalService;
    private AdoptionService adoptionService;
    private ProbationService probationService;
    private HealthRecordService healthRecordService;
    private StatisticsService statisticsService;

    private Animal bodza;   // kutya, 4 éves örökbefogadható
    private Animal pottyi;  // macska, 1 éves örökbefogadható
    private Animal morzsi;  // kutya, 7 éves karanténban

    @BeforeEach
    void setUp() {
        data = new ShelterData();
        data.getSectors().add(new Sector(1, "Északi szektor", true));
        data.getKennels().add(new Kennel(101, 1, "kutya", 3, true));
        data.getKennels().add(new Kennel(301, 1, "macska", 4, true));

        bodza = new Animal(1, "Bodza", "kutya", "keverék", 4, "nőstény", "2026-03-12", 101, null);
        pottyi = new Animal(2, "Pötyi", "macska", "házi rövidszőrű", 1, "nőstény", "2026-06-09", 301, null);
        morzsi = new Animal(3, "Morzsi", "kutya", "labrador keverék", 7, "kan", "2026-04-02", 101, null);
        morzsi.setStatus(STATUS_ANIMAL.KARANTENBAN_KEZELES_ALATT);
        data.getAnimals().add(bodza);
        data.getAnimals().add(pottyi);
        data.getAnimals().add(morzsi);

        data.getAdopters().add(new Adopter(1, "Tóth Réka", "reka.toth@example.com", "+36 30 123 4567"));
        data.getAdopters().add(new Adopter(2, "Farkas Bence", "bence.farkas@example.com", "+36 20 234 5678"));

        animalService = new AnimalService(data);
        adoptionService = new AdoptionService(data, animalService);
        probationService = new ProbationService(data, animalService);
        healthRecordService = new HealthRecordService(data);
        statisticsService = new StatisticsService(data);
    }

    //Jelentkezés

    @Test
    void submitApplication_Valid_CreatesPendingApplication() {
        Application app = adoptionService.submitApplication(1, 1, LocalDate.of(2026, 8, 2));

        assertEquals(1, app.getId());
        assertEquals(STATUS.ELBIRALAS_ALATT, app.getStatus());
        assertEquals(1, data.getApplications().size());
    }

    @Test
    void submitApplication_SameAdopterSameAnimalTwice_ThrowException() {
        adoptionService.submitApplication(1, 1, LocalDate.now());

        assertThrows(IllegalArgumentException.class,
                () -> adoptionService.submitApplication(1, 1, LocalDate.now()));
    }

    @Test
    void submitApplication_DifferentAdoptersSameAnimal_BothAccepted() {
        adoptionService.submitApplication(1, 1, LocalDate.now());
        adoptionService.submitApplication(2, 1, LocalDate.now());

        assertEquals(2, data.getApplications().size());
    }

    @Test
    void submitApplication_AnimalNotAdoptable_ThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> adoptionService.submitApplication(1, 3, LocalDate.now()));
    }

    @Test
    void submitApplication_UnknownAdopter_ThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> adoptionService.submitApplication(99, 1, LocalDate.now()));
    }

    @Test
    void submitApplication_UnknownAnimal_ThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> adoptionService.submitApplication(1, 99, LocalDate.now()));
    }

    @Test
    void submitApplication_NullDate_ThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> adoptionService.submitApplication(1, 1, null));
    }

    //Elbírálás 

    @Test
    void approveApplication_AnimalGoesOnProbationAndLeavesKennel() {
        Application app = adoptionService.submitApplication(1, 1, LocalDate.now());

        adoptionService.reviewApplication(app.getId(), true);

        assertEquals(STATUS.ELFOGADVA, app.getStatus());
        assertEquals(STATUS_ANIMAL.PROBAIDON, bodza.getStatus());
        assertNull(bodza.getKennelId());
    }

    @Test
    void reviewApplication_AlreadyReviewed_ThrowException() {
        Application app = adoptionService.submitApplication(1, 1, LocalDate.now());
        adoptionService.reviewApplication(app.getId(), false);

        assertThrows(IllegalArgumentException.class,
                () -> adoptionService.reviewApplication(app.getId(), true));
    }

    //Keresés (örökbefogadó)

    @Test
    void searchBySpecies_ReturnsOnlyAdoptableAnimalsOfThatSpecies() {
        List<Animal> dogs = adoptionService.searchBySpecies("KUTYA");

        assertEquals(1, dogs.size());           //Morzsi karanténban van nem jelenik meg
        assertEquals("Bodza", dogs.get(0).getName());
    }

    @Test
    void searchByName_PartialName_FindsAnimal() {
        List<Animal> result = adoptionService.searchByName("pöt");

        assertEquals(1, result.size());
        assertEquals("Pötyi", result.get(0).getName());
    }

    @Test
    void searchBySpecies_BlankInput_ThrowException() {
        assertThrows(IllegalArgumentException.class, () -> adoptionService.searchBySpecies("  "));
    }

    @Test
    void searchByAge_MinGreaterThanMax_ThrowException() {
        assertThrows(IllegalArgumentException.class, () -> adoptionService.searchByAge(5, 2));
    }

    @Test
    void searchByAge_NegativeAge_ThrowException() {
        assertThrows(IllegalArgumentException.class, () -> adoptionService.searchByAge(-1, 3));
    }

    //Próbaidő

    @Test
    void endProbation_Successful_AnimalBecomesAdopted() {
        Application app = adoptionService.submitApplication(1, 1, LocalDate.now());
        adoptionService.reviewApplication(app.getId(), true);

        probationService.endProbation(1, true, null, LocalDate.of(2026, 9, 1));

        assertEquals(STATUS_ANIMAL.OROKBEFOGADOTT, bodza.getStatus());
        assertEquals("2026-09-01", bodza.getAdoptionDate());
    }

    @Test
    void endProbation_FailedWithoutKennel_ThrowException() {
        bodza.setStatus(STATUS_ANIMAL.PROBAIDON);
        bodza.setKennelId(null);

        assertThrows(IllegalArgumentException.class,
                () -> probationService.endProbation(1, false, null));
    }

    @Test
    void endProbation_AnimalNotOnProbation_ThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> probationService.endProbation(1, true, null));
    }

    //Egészségügy, állatok, statisztika

    @Test
    void addHealthRecord_InvalidDate_ThrowException() {
        assertThrows(DateTimeParseException.class,
                () -> healthRecordService.addHealthRecord(1, "2026-13-45", "oltás", "Dr. Tóth Márton"));
    }

    @Test
    void addAnimal_InvalidSpecies_ThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> animalService.addAnimal("Nemo", "hal", "bohóchal", 1, "kan", "2026-05-01", null));
    }


    @Test
    void statistics_FromDateAfterToDate_ThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> statisticsService.getIncomingStat("2026-12-31", "2026-01-01"));
    }

    //Terheléses teszt

    @Test
    void loadTest_ManyAnimalsAndApplications() {
        ShelterData big = new ShelterData();
        for (int i = 1; i <= 2000; i++) {
            big.getAdopters().add(new Adopter(i, "Örökbefogadó " + i, "user" + i + "@example.com", "+36 1 000 0000"));
        }
        for (int i = 1; i <= 20000; i++) {
            String species = (i % 2 == 0) ? "kutya" : "macska";
            big.getAnimals().add(new Animal(i, "Állat " + i, species, "keverék", i % 15, "kan", "2026-01-01", null, null));
        }
        AnimalService bigAnimals = new AnimalService(big);
        AdoptionService bigAdoption = new AdoptionService(big, bigAnimals);

        assertTimeout(Duration.ofSeconds(5), () -> {
            for (int i = 1; i <= 2000; i++) {
                bigAdoption.submitApplication(i, i, LocalDate.now());
            }
            for (int i = 0; i < 100; i++) {
                bigAdoption.searchBySpecies("kutya");
                bigAdoption.searchByAge(2, 6);
            }
        });

        assertEquals(2000, big.getApplications().size());
        assertEquals(10000, bigAdoption.searchBySpecies("kutya").size());
    }
}