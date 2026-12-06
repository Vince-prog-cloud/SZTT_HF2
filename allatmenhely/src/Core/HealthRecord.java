package Core;

public class HealthRecord {
    private int id;
    private int animalId;
    private String date;
    private String type;        // pl. "általános vizsgálat", "oltás"
    private String performedBy;

    public HealthRecord(int id, int animalId, String date, String type, String performedBy) { 
        this.id = id;
        this.animalId = animalId;
        this.date = date;
        this.type = type;
        this.performedBy = performedBy;
    }

    // Csak getterek (a korábbi bejegyzések nem módosíthatók)
    public int getId() { return id; }
    public int getAnimalId() { return animalId; }
    public String getDate() { return date; }
    public String getType() { return type; }
    public String getPerformedBy() { return performedBy; }

    @Override
    public String toString() {
        return "#" + id + " | Állat ID: " + animalId + " | Dátum: " + date + " | Típus: " + type + " | Elvégezte: " + performedBy;
    }
}