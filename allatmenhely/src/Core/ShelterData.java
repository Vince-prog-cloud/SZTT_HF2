package Core;

import java.util.ArrayList;
import java.util.List;

public class ShelterData {
    private List<Sector> sectors = new ArrayList<>();
    private List<Kennel> kennels = new ArrayList<>();
    private List<Caretaker> caretakers = new ArrayList<>();
    private List<Animal> animals = new ArrayList<>();
    private List<HealthRecord> healthRecords = new ArrayList<>();
    private List<Adopter> adopters = new ArrayList<>();
    private List<Application> applications = new ArrayList<>();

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