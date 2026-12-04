package Core;

public class Kennel {
    private int id;
    private int sectorId;
    private String animalType; // "kutya" vagy "macska"
    private int capacity;
    private boolean active;

    public Kennel(int id, int sectorId, String animalType, int capacity, boolean active) { 
        this.id = id;
        this.sectorId = sectorId;
        this.animalType = animalType;
        this.capacity = capacity;
        this.active = active;
    }

    // Getterek és setterek
    public int getId() { return id; }
    public int getSectorId() { return sectorId; }
    public String getAnimalType() { return animalType; }
    public int getCapacity() { return capacity; }
    public boolean isActive() { return active; }
}