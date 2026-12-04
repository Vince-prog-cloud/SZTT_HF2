package io;

import Core.ShelterData;
import Core.Sector;
import Core.Kennel;

public class DataValidator {

    public void validate(ShelterData data) {
        // TODO: hívja meg az alábbi ellenőrzéseket, hiba esetén dobjon IllegalArgumentException-t
    }

    private void validateSectors(ShelterData data) { /* TODO: egyedi ID, nem üres név */
        java.util.List<Sector> sectorsList = data.getSectors();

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
        java.util.List<Core.Kennel> kennelsList = data.getKennels();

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
    private void validateAnimals(ShelterData data) { /* TODO: létező és aktív kennelId, faj egyezés, kennel kapacitás, dátumformátum */ }
    private void validateHealthRecords(ShelterData data) { /* TODO: létező animalId, dátumformátum */ }
    private void validateApplications(ShelterData data) { /* TODO: létező animalId és adopterId, dátumformátum */ }
}