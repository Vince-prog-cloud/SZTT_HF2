package UI;

import Core.Caretaker;
import service.AdoptionService;
import service.AnimalService;
import java.util.Scanner;

public class CaretakerMenu implements RoleMenu {
    private final Caretaker currentCaretaker;
    private final AnimalService animalService;
    private final AdoptionService adoptionService;

    public CaretakerMenu(Caretaker currentCaretaker, AnimalService animalService, AdoptionService adoptionService) {
        this.currentCaretaker = currentCaretaker;
        this.animalService = animalService;
        this.adoptionService = adoptionService;
    }

    @Override
    public void show(Scanner scanner) { /* TODO: fő ciklus */ }

    private void handleAnimals(Scanner scanner) { /* TODO */ }
    private void handleHealthRecords(Scanner scanner) { /* TODO */ }
    private void handleApplications(Scanner scanner) { /* TODO */ }
    private void handleProbation(Scanner scanner) { /* TODO */ }
}