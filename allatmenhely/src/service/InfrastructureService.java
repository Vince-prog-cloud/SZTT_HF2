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

    public List<Sector> getAllSectors() {
        return data.getSectors();
    }
    public Sector addSector(String name) {
        int newId = data.getSectors().stream()
                .mapToInt(Sector::getId)
                .max()
                .orElse(0) + 1;
        Sector newSector = new Sector(newId, name, true);
        data.getSectors().add(newSector);
        return newSector;
    }
    public void updateSector(int sectorId, String newName) {
        for (Sector sector : data.getSectors()) {
            if (sector.getId() == sectorId) {
                sector.setName(newName);
                return;
            }
        }
    }
    public void deactivateSector(int sectorId) {
        for (Sector sector : data.getSectors()) {
            if (sector.getId() == sectorId) {
                sector.setActive(false);
                for (Kennel kennel : data.getKennels()) {
                    if (kennel.getSectorId() == sectorId) {
                        kennel.setActive(false);
                    }
                }
                return;
            }
        }
     }

    public List<Kennel> getAllKennels() {
        return data.getKennels();
    }
    public Kennel addKennel(int sectorId, int newKennelId, String animalType, int capacity) {
        int kennelCount = 0;
        for (Kennel k : data.getKennels()) {
            if (k.getSectorId() == sectorId) {
                kennelCount++;
            }
        }
        if (kennelCount >= 10) {
            throw new IllegalArgumentException("Egy szektorban maximum 10 kennel lehet.");
        }
        Kennel newKennel = new Kennel(newKennelId, sectorId, animalType, capacity, true);
        data.getKennels().add(newKennel);
        return newKennel;
     }
    public void updateKennel(int kennelId, String animalType, int capacity) {
        for (Kennel kennel : data.getKennels()) {
            if (kennel.getId() == kennelId) {
                kennel.setAnimalType(animalType);
                kennel.setCapacity(capacity);
                return;
            }
        }
    }
    public void deactivateKennel(int kennelId) {
        for (Kennel kennel : data.getKennels()) {
            if (kennel.getId() == kennelId) {
                kennel.setActive(false);
                return;
            }
        }
    }
}