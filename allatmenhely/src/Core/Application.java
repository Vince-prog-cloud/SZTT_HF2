package Core;

public class Application {
    private int id;
    private int animalId;
    private int adopterId;
    private String applicationDate;
    private STATUS status; // "elbírálás alatt", "ELFOGADVA", "ELUTASITVA"

    public Application(int id, int animalId, int adopterId, String applicationDate, STATUS status) { 
        this.id = id;
        this.animalId = animalId;
        this.adopterId = adopterId;
        this.applicationDate = applicationDate;
        this.status = status;
    }

    public int getId() { return id; }
    public int getAnimalId() { return animalId; }
    public int getAdopterId() { return adopterId; }
    public String getApplicationDate() { return applicationDate; }
    public STATUS getStatus() { return status; }
    public void setStatus(STATUS status) { this.status = status; }

    @Override
    public String toString() {
        return "Application{" +
                "id=" + id +
                ", animalId=" + animalId +
                ", adopterId=" + adopterId +
                ", applicationDate='" + applicationDate + '\'' +
                ", status=" + status +
                '}';
    }
}