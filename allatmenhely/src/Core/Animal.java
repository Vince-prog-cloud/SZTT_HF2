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
                  String gender, String intakeDate, String status, Integer kennelId, String adoptionDate) { /* TODO */ }

    // Getterek és setterek
}