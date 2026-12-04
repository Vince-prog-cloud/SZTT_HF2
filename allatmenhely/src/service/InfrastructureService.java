package service;

import Core.Kennel;
import Core.Sector;
import Core.ShelterData;
import java.util.List;

public class InfrastructureService {
    private final ShelterData data;

    public InfrastructureService(ShelterData data) {
        this.data = data;
    }

    public List<Sector> getAllSectors() { throw new UnsupportedOperationException("TODO"); }
    public Sector addSector(String name) { throw new UnsupportedOperationException("TODO"); }
    public void updateSector(int sectorId, String newName) { /* TODO */ }
    public void deactivateSector(int sectorId) { /* TODO: ellenőrizni, hogy nincs-e benne aktív kennel */ }

    public List<Kennel> getAllKennels() { throw new UnsupportedOperationException("TODO"); }
    public Kennel addKennel(int sectorId, String animalType, int capacity) { /* TODO: max 10 kennel/szektor */ throw new UnsupportedOperationException("TODO"); }
    public void updateKennel(int kennelId, String animalType, int capacity) { /* TODO */ }
    public void deactivateKennel(int kennelId) { /* TODO */ }
}