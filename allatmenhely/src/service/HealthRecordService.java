package service;

import Core.Animal;
import Core.HealthRecord;
import Core.ShelterData;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HealthRecordService {
    private final ShelterData data;

    public HealthRecordService(ShelterData data) {
        this.data = data;
    }

    public List<HealthRecord> getAllHealthRecords() {
        return Collections.unmodifiableList(data.getHealthRecords());
    }

    public List<HealthRecord> getHealthRecordsForAnimal(int animalId) {
        requireAnimalExists(animalId);

        List<HealthRecord> result = new ArrayList<>();
        for (HealthRecord record : data.getHealthRecords()) {
            if (record.getAnimalId() == animalId) {
                result.add(record);
            }
        }
        return Collections.unmodifiableList(result);
    }

    public HealthRecord addHealthRecord(int animalId, String date, String type, String performedBy) {
        requireAnimalExists(animalId);

        if (date == null || date.isBlank()) {
            throw new IllegalArgumentException("A dátum megadása kötelező.");
        }
        LocalDate.parse(date);

        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Az esemény típusa kötelező.");
        }
        if (performedBy == null || performedBy.isBlank()) {
            throw new IllegalArgumentException("Az elvégző személy megadása kötelező.");
        }

        int maxId = 0;
        for (HealthRecord record : data.getHealthRecords()) {
            if (record.getId() > maxId) {
                maxId = record.getId();
            }
        }

        HealthRecord newRecord = new HealthRecord(maxId + 1, animalId, date, type, performedBy);
        data.getHealthRecords().add(newRecord);
        return newRecord;
    }

    private void requireAnimalExists(int animalId) {
        for (Animal animal : data.getAnimals()) {
            if (animal.getId() == animalId) {
                return;
            }
        }
        throw new IllegalArgumentException("Nem létező állat azonosító: " + animalId);
    }
}