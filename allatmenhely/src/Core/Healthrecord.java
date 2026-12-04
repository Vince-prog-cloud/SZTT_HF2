package Core;

public class HealthRecord {
    private int id;
    private int animalId;
    private String date;
    private String type;        // pl. "általános vizsgálat", "oltás"
    private String performedBy;

    public HealthRecord(int id, int animalId, String date, String type, String performedBy) { /* TODO */ }

    // Csak getterek (a korábbi bejegyzések nem módosíthatók)
}