package io;

import Core.ShelterData;

public class DataValidator {

    public void validate(ShelterData data) {
        // TODO: hívja meg az alábbi ellenőrzéseket, hiba esetén dobjon IllegalArgumentException-t
    }

    private void validateSectors(ShelterData data) { /* TODO: egyedi ID, nem üres név */ }
    private void validateKennels(ShelterData data) { /* TODO: létező sectorId, max 10 kennel/szektor, capacity > 0, inaktív szektorban nincs aktív kennel */ }
    private void validateAnimals(ShelterData data) { /* TODO: létező és aktív kennelId, faj egyezés, kennel kapacitás, dátumformátum */ }
    private void validateHealthRecords(ShelterData data) { /* TODO: létező animalId, dátumformátum */ }
    private void validateApplications(ShelterData data) { /* TODO: létező animalId és adopterId, dátumformátum */ }
}