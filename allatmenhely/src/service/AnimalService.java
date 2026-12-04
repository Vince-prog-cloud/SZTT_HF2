package service;

import Core.Animal;
import Core.HealthRecord;
import Core.ShelterData;
import java.util.List;
import java.util.function.Predicate;

public class AnimalService {
    private final ShelterData data;

    public AnimalService(ShelterData data) {
        this.data = data;
    }

    public List<Animal> getAllAnimals() { throw new UnsupportedOperationException("TODO"); }
    public Animal getAnimalById(int animalId) { throw new UnsupportedOperationException("TODO"); }

    public Animal addAnimal(String name, String species, String breed, int age,
                            String gender, String intakeDate, String status, Integer kennelId) {
        throw new UnsupportedOperationException("TODO");
    }

    public void updateAnimal(int animalId, String name, String breed, int age, String status) { /* TODO */ }
    public void placeAnimalInKennel(int animalId, int kennelId) { /* TODO: aktív kennel, faj egyezés, szabad hely */ }

    public HealthRecord addHealthRecord(int animalId, String date, String type, String performedBy) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<HealthRecord> getHealthRecordsForAnimal(int animalId) {
        throw new UnsupportedOperationException("TODO");
    }

    // OCP: bármilyen szűrési feltétel átadható a metódus módosítása nélkül
    public List<Animal> searchAnimals(Predicate<Animal> filter) {
        throw new UnsupportedOperationException("TODO");
    }
}