package UI;

import Core.Adopter;
import Core.Caretaker;
import Core.ShelterData;
import UI.AdminMenu;
import UI.CaretakerMenu;
import UI.AdopterMenu;
import service.AdoptionService;
import service.AnimalService;
import service.InfrastructureService;
import service.StatisticsService;
import service.HealthRecordService;
import service.ProbationService;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final ShelterData data;
    private final InfrastructureService infrastructureService;
    private final AnimalService animalService;
    private final AdoptionService adoptionService;
    private final StatisticsService statisticsService;
    private final HealthRecordService healthRecordService;
    private final ProbationService probationService;
    private final Scanner scanner;

    public ConsoleUI(ShelterData data, InfrastructureService infrastructureService,
                     AnimalService animalService, AdoptionService adoptionService,
                     StatisticsService statisticsService, HealthRecordService healthRecordService, ProbationService probationService) {
        this.data = data;
        this.infrastructureService = infrastructureService;
        this.animalService = animalService;
        this.adoptionService = adoptionService;
        this.statisticsService = statisticsService;
        this.healthRecordService = healthRecordService;
        this.probationService = probationService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n=== Szerepkör kiválasztása ===");
            System.out.println("1. Adminisztrátor");
            System.out.println("2. Gondozó");
            System.out.println("3. Örökbefogadó");
            System.out.println("0. Kilépés");
            System.out.print("Választás: ");

            String input = scanner.nextLine().trim();
            RoleMenu menu = null;

            switch (input) {
                case "1":
                    menu = new AdminMenu(infrastructureService, statisticsService);
                    break;
                case "2":
                    Caretaker caretaker = selectCaretaker();
                    if (caretaker != null) {
                        menu = new CaretakerMenu(caretaker, animalService, adoptionService, healthRecordService, probationService);
                    }
                    break;
                case "3":
                    Adopter adopter = selectAdopter();
                    if (adopter != null) {
                        menu = new AdopterMenu(adopter, animalService, adoptionService);
                    }
                    break;
                case "0":
                    System.out.println("Kilépés...");
                    return;
                default:
                    System.out.println("Érvénytelen választás.");
            }

            if (menu != null) {
                menu.show(scanner);
            }
        }
    }

    private Caretaker selectCaretaker() {
        List<Caretaker> caretakers = data.getCaretakers();
        if (caretakers == null || caretakers.isEmpty()) {
            System.out.println("Nincs elérhető gondozó.");
            return null;
        }

        while (true) {
            System.out.println("\n--- Gondozó kiválasztása ---");
            for (int i = 0; i < caretakers.size(); i++) {
                Caretaker c = caretakers.get(i);
                System.out.println((i + 1) + ". " + c.getName() + " (ID: " + c.getId() + ")");
            }
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice == 0) {
                    return null;
                }
                if (choice >= 1 && choice <= caretakers.size()) {
                    return caretakers.get(choice - 1);
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Érvénytelen sorszám.");
        }
    }

    private Adopter selectAdopter() {
        List<Adopter> adopters = data.getAdopters();
        if (adopters == null || adopters.isEmpty()) {
            System.out.println("Nincs elérhető örökbefogadó.");
            return null;
        }

        while (true) {
            System.out.println("\n--- Örökbefogadó kiválasztása ---");
            for (int i = 0; i < adopters.size(); i++) {
                Adopter a = adopters.get(i);
                System.out.println((i + 1) + ". " + a.getName() + " (ID: " + a.getId() + ")");
            }
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice == 0) {
                    return null;
                }
                if (choice >= 1 && choice <= adopters.size()) {
                    return adopters.get(choice - 1);
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Érvénytelen sorszám.");
        }
    }
}