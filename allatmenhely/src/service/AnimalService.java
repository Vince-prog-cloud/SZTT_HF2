package service;

import Core.Animal;
import Core.Kennel;
import Core.ShelterData;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public class AnimalService {
    private static final Set<String> VALID_SPECIES = Set.of("kutya", "macska");
    private static final Set<String> VALID_STATUSES = Set.of(
            "örökbefogadható",
            "karanténban/kezelés alatt",
            "próbaidőn",
            "örökbe fogadott"
    );

    private final ShelterData data;

    public AnimalService(ShelterData data) {
        this.data = data;
    }

    public List<Animal> getAllAnimals() {
        return data.getAnimals();
    }

    public Animal getAnimalById(int animalId) {
        for (Animal animal : data.getAnimals()) {
            if (animal.getId() == animalId) {
                return animal;
            }
        }
        return null;
    }

    public Animal addAnimal(String name, String species, String breed, int age,
                            String gender, String intakeDate, String status, Integer kennelId) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Az állat neve nem lehet üres.");
        }
        if (species == null || !VALID_SPECIES.contains(species.toLowerCase())) {
            throw new IllegalArgumentException("A faj csak 'kutya' vagy 'macska' lehet.");
        }
        if (breed == null || breed.isBlank()) {
            throw new IllegalArgumentException("A fajta nem lehet üres.");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Az életkor nem lehet negatív.");
        }
        if (gender == null || gender.isBlank()) {
            throw new IllegalArgumentException("A nem nem lehet üres.");
        }
        if (intakeDate == null || intakeDate.isBlank()) {
            throw new IllegalArgumentException("A bekerülés dátuma kötelező.");
        }
        LocalDate.parse(intakeDate);

        if (status == null || !VALID_STATUSES.contains(status.toLowerCase())) {
            throw new IllegalArgumentException("Érvénytelen státusz.");
        }

        if (kennelId != null) {
            validateKennelPlacement(species, kennelId, null);
        }

        int maxId = 0;
        for (Animal a : data.getAnimals()) {
            if (a.getId() > maxId) {
                maxId = a.getId();
            }
        }

        Animal animal = new Animal(maxId + 1, name, species.toLowerCase(), breed, age,
                gender, intakeDate, status.toLowerCase(), kennelId, null);
        data.getAnimals().add(animal);
        return animal;
    }

    public void updateAnimal(int animalId, String name, String breed, int age, String status) {
        Animal animal = requireAnimal(animalId);

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Az állat neve nem lehet üres.");
        }
        if (breed == null || breed.isBlank()) {
            throw new IllegalArgumentException("A fajta nem lehet üres.");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Az életkor nem lehet negatív.");
        }
        if (status == null || !VALID_STATUSES.contains(status.toLowerCase())) {
            throw new IllegalArgumentException("Érvénytelen státusz.");
        }

        animal.setName(name);
        animal.setBreed(breed);
        animal.setAge(age);
        animal.setStatus(status.toLowerCase());
    }

    public void placeAnimalInKennel(int animalId, int kennelId) {
        Animal animal = requireAnimal(animalId);
        validateKennelPlacement(animal.getSpecies(), kennelId, animalId);
        animal.setKennelId(kennelId);
    }

    public List<Animal> searchAnimals(Predicate<Animal> filter) {
        List<Animal> result = new ArrayList<>();
        for (Animal animal : data.getAnimals()) {
            if (filter == null || filter.test(animal)) {
                result.add(animal);
            }
        }
        return result;
    }

    private Animal requireAnimal(int animalId) {
        Animal animal = getAnimalById(animalId);
        if (animal == null) {
            throw new IllegalArgumentException("Nem létező állat azonosító: " + animalId);
        }
        return animal;
    }

    private void validateKennelPlacement(String species, int kennelId, Integer excludeAnimalId) {
        Kennel kennel = null;
        for (Kennel k : data.getKennels()) {
            if (k.getId() == kennelId) {
                kennel = k;
                break;
            }
        }
        if (kennel == null) {
            throw new IllegalArgumentException("Nem létező kennel azonosító: " + kennelId);
        }
        if (!kennel.isActive()) {
            throw new IllegalArgumentException("Inaktív kennelbe nem helyezhető el állat.");
        }
        if (!kennel.getAnimalType().equalsIgnoreCase(species)) {
            throw new IllegalArgumentException("A kennel típusa (" + kennel.getAnimalType()
                    + ") nem egyezik az állat fajával (" + species + ").");
        }

        int currentCount = 0;
        for (Animal a : data.getAnimals()) {
            if (Integer.valueOf(kennelId).equals(a.getKennelId())) {
                if (excludeAnimalId == null || a.getId() != excludeAnimalId) {
                    currentCount++;
                }
            }
        }

        if (currentCount >= kennel.getCapacity()) {
            throw new IllegalArgumentException("A kennel megtelt (kapacitás: " + kennel.getCapacity() + ").");
        }
    }
}