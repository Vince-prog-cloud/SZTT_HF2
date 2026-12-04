package Core;

public class Animal {
    private int id;
    private String name;
    private String species;      // "kutya" vagy "macska"
    private String breed;
    private int age;
    private String gender;       // "kan" vagy "nőstény"
    private String intakeDate;   // "YYYY-MM-DD"
    private String status;       // "örökbefogadható", "karanténban/kezelés alatt", "próbaidőn", "örökbe fogadott"
    private Integer kennelId;    // lehet null (próbaidő / örökbe fogadott)
    private String adoptionDate; // lehet null

    public Animal(int id, String name, String species, String breed, int age,
                  String gender, String intakeDate, String status, Integer kennelId, String adoptionDate) { 
        this.id = id;
        this.name = name;
        this.species = species;
        this.breed = breed;
        this.age = age;
        this.gender = gender;
        this.intakeDate = intakeDate;
        this.status = status;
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
    public String getStatus() { return status; }
    public Integer getKennelId() { return kennelId; }
    public String getAdoptionDate() { return adoptionDate; }
}