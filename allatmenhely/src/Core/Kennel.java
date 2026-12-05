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

    public int getId() { return id; }
    public int getSectorId() { return sectorId; }
    public String getAnimalType() { return animalType; }
    public int getCapacity() { return capacity; }
    public boolean isActive() { return active; }

    public void setSectorId(int sectorId) { this.sectorId = sectorId; }
    public void setAnimalType(String animalType) { this.animalType = animalType; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return "Kennel #" + id + " | Szektor: " + sectorId + " | Típus: " + animalType
                + " | Kapacitás: " + capacity + " | " + (active ? "aktív" : "inaktív");
    }
}