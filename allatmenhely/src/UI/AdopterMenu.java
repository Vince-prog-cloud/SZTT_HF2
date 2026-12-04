package ui;

import Core.Adopter;
import service.AdoptionService;
import service.AnimalService;
import java.util.Scanner;

public class AdopterMenu implements RoleMenu {
    private final Adopter currentAdopter;
    private final AnimalService animalService;
    private final AdoptionService adoptionService;

    public AdopterMenu(Adopter currentAdopter, AnimalService animalService, AdoptionService adoptionService) {
        this.currentAdopter = currentAdopter;
        this.animalService = animalService;
        this.adoptionService = adoptionService;
    }

    @Override
    public void show(Scanner scanner) { /* TODO: fő ciklus */ }

    private void handleSearchAnimals(Scanner scanner) { /* TODO */ }
    private void handleSubmitApplication(Scanner scanner) { /* TODO */ }
}