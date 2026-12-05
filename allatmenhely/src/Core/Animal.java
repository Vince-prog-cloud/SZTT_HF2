package Core;

public class Animal {
    private int id;
    private String name;
    private String species;      // "kutya" vagy "macska"
    private String breed;
    private int age;
    private String gender;       // "kan" vagy "nőstény"
    private String intakeDate;   // "YYYY-MM-DD"
    private STATUS_ANIMAL status;       // "örökbefogadható", "karanténban/kezelés alatt", "próbaidőn", "örökbe fogadott"
    private Integer kennelId;    // lehet null (próbaidő / örökbe fogadott)
    private String adoptionDate; // lehet null

    public Animal(int id, String name, String species, String breed, int age,
                  String gender, String intakeDate, Integer kennelId, String adoptionDate) { 
        this.id = id;
        this.name = name;
        this.species = species;
        this.breed = breed;
        this.age = age;
        this.gender = gender;
        this.intakeDate = intakeDate;
        this.status = STATUS_ANIMAL.OROKBEFOGADHATO; // Alapértelmezett állapot
        this.kennelId = kennelId;
        this.adoptionDate = adoptionDate;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public String getBreed() { return breed; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getIntakeDate() { return intakeDate; }
    public STATUS_ANIMAL getStatus() { return status; }
    public Integer getKennelId() { return kennelId; }
    public String getAdoptionDate() { return adoptionDate; }

    public void setName(String name) { this.name = name; }
    public void setBreed(String breed) { this.breed = breed; }
    public void setAge(int age) { this.age = age; }
    public void setStatus(STATUS_ANIMAL status) { this.status = status; }
    public void setKennelId(Integer kennelId) { this.kennelId = kennelId; }
    public void setAdoptionDate(String adoptionDate) { this.adoptionDate = adoptionDate; }
    public void setIntakeDate(String intakeDate) { this.intakeDate = intakeDate; }
    public void setSpecies(String species) { this.species = species; }
    public void setGender(String gender) { this.gender = gender; }

    @Override
    public String toString() {
        return "#" + id + " | " + name + " (" + species + ", " + breed + ", " + age + " éves, " + gender + ")"
                + " | Státusz: " + status
                + " | Kennel: " + (kennelId != null ? kennelId : "-")
                + " | Bekerült: " + intakeDate
                + (adoptionDate != null ? " | Örökbefogadva: " + adoptionDate : "");
    }
}