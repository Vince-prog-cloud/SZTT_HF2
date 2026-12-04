package io;

import Core.ShelterData;
import Core.Sector;
import Core.Kennel;
import Core.Animal;
import Core.HealthRecord;
import Core.Application;
import Core.Adopter;
import java.util.List;

public class DataValidator {

    public void validate(ShelterData data) {
        try{
            validateSectors(data);
            validateKennels(data);
            validateAnimals(data);
            validateHealthRecords(data);
            validateApplications(data);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Adatvalidációs hiba: " + e.getMessage(), e);
        }
    }

    private void validateSectors(ShelterData data) {
        List<Sector> sectorsList = data.getSectors();

        if (sectorsList == null) {
            throw new IllegalArgumentException("Sectors list is null");
        }
        for (Sector sector : sectorsList) {
            for (Sector otherSector : sectorsList) {
                if (sector != otherSector && sector.getId() == otherSector.getId()) {
                    throw new IllegalArgumentException("Duplicate sector ID: " + sector.getId());
                }
            }
            if (sector.getName() == null || sector.getName().isEmpty()) {
                throw new IllegalArgumentException("Sector name is null or empty");
            }
        }
    }

    private void validateKennels(ShelterData data) {
        List<Kennel> kennelsList = data.getKennels();

        for (Kennel kennel : kennelsList) {
            boolean sectorExists = false;
            for (Sector sector : data.getSectors()) {
                if (kennel.getSectorId() == sector.getId()) {
                    sectorExists = true;
                    if (!sector.isActive() && kennel.isActive()) {
                        throw new IllegalArgumentException("Active kennel in inactive sector: " + kennel.getId());
                    }
                    break;
                }
            }
            if (!sectorExists) {
                throw new IllegalArgumentException("Kennel with non-existent sector ID: " + kennel.getId());
            }
            if (kennel.getCapacity() <= 0) {
                throw new IllegalArgumentException("Kennel with non-positive capacity: " + kennel.getId());
            }
        }
    }
    private void validateAnimals(ShelterData data) {
        List<Kennel> kennelsList = data.getKennels();
        List<Animal> animalsList = data.getAnimals();

        for (Animal animal : animalsList) {
            if (animal.getKennelId() != null) {
                boolean kennelExists = false;
                for (Kennel kennel : kennelsList) {
                    if (animal.getKennelId().equals(kennel.getId())) {
                        kennelExists = true;
                        if (!kennel.isActive()) {
                            throw new IllegalArgumentException("Animal assigned to inactive kennel: " + animal.getId());
                        }
                        break;
                    }
                }
                if (!kennelExists) {
                    throw new IllegalArgumentException("Animal assigned to non-existent kennel: " + animal.getId());
                }
            }
        }
     }
    private void validateHealthRecords(ShelterData data) {
        List<HealthRecord> healthRecordsList = data.getHealthRecords();

        for (HealthRecord record : healthRecordsList) {
            boolean animalExists = false;
            for (Animal animal : data.getAnimals()) {
                if (record.getAnimalId() == animal.getId()) {
                    animalExists = true;
                    break;
                }
            }
            if (!record.getDate().matches("\\d{4}-\\d{2}-\\d{2}")) {
                throw new IllegalArgumentException("Health record with invalid date format: " + record.getId());
            }
            if (!animalExists) {
                throw new IllegalArgumentException("Health record with non-existent animal ID: " + record.getId());
            }
        }
    }
    private void validateApplications(ShelterData data) {
        List<Application> applicationsList = data.getApplications();

        for (Application application : applicationsList) {
            boolean animalExists = false;
            for (Animal animal : data.getAnimals()) {
                if (application.getAnimalId() == animal.getId()) {
                    animalExists = true;
                    break;
                }
            }
            if (!animalExists) {
                throw new IllegalArgumentException("Application with non-existent animal ID: " + application.getId());
            }

            boolean adopterExists = false;
            for (Adopter adopter : data.getAdopters()) {
                if (application.getAdopterId() == adopter.getId()) {
                    adopterExists = true;
                    break;
                }
            }
            if (!adopterExists) {
                throw new IllegalArgumentException("Application with non-existent adopter ID: " + application.getId());
            }

            if (!application.getApplicationDate().matches("\\d{4}-\\d{2}-\\d{2}")) {
                throw new IllegalArgumentException("Application with invalid date format: " + application.getId());
            }
        }
    }
}