package Core;

import java.util.List;

public class ShelterData {
    private List<Sector> sectors;
    private List<Kennel> kennels;
    private List<Caretaker> caretakers;
    private List<Animal> animals;
    private List<HealthRecord> healthRecords;
    private List<Adopter> adopters;
    private List<Application> applications;

    public List<Sector> getSectors() {
        return sectors;
    }
    public List<Kennel> getKennels() {
        return kennels;
    }
    public List<Caretaker> getCaretakers() {
        return caretakers;
    }
    public List<Animal> getAnimals() {
        return animals;
    }
    public List<HealthRecord> getHealthRecords() {
        return healthRecords;
    }
    public List<Adopter> getAdopters() {
        return adopters;
    }
    public List<Application> getApplications() {
        return applications;
    }
    
    public ShelterData() {
    }
}