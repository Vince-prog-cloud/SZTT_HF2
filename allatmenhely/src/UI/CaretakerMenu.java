package UI;

import Core.Caretaker;
import service.AdoptionService;
import service.AnimalService;
import service.HealthRecordService;
import service.ProbationService;
import java.util.Scanner;

public class CaretakerMenu implements RoleMenu {
    private final Caretaker currentCaretaker;
    private final AnimalService animalService;
    private final AdoptionService adoptionService;
    private final HealthRecordService healthRecordService;
    private final ProbationService probationService;

    public CaretakerMenu(Caretaker currentCaretaker, AnimalService animalService, AdoptionService adoptionService, HealthRecordService healthRecordService, ProbationService probationService) {
        this.currentCaretaker = currentCaretaker;
        this.animalService = animalService;
        this.adoptionService = adoptionService;
        this.healthRecordService = healthRecordService;
        this.probationService = probationService;
    }

    @Override
    public void show(Scanner scanner) {
        while (true) {
            System.out.println("\n=== Gondozó menü ===");
            System.out.println("1. Állatok kezelése");
            System.out.println("2. Egészségügyi rekordok kezelése");
            System.out.println("3. Örökbefogadási kérelmek kezelése");
            System.out.println("4. Próbaidő kezelése");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    handleAnimals(scanner);
                    break;
                case "2":
                    handleHealthRecords(scanner);
                    break;
                case "3":
                    handleApplications(scanner);
                    break;
                case "4":
                    handleProbation(scanner);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Érvénytelen választás.");
            }
        }
    }

    private void handleAnimals(Scanner scanner) { 
        while (true) {
            System.out.println("\n--- Állatok kezelése ---");
            System.out.println("1. Állatok listázása");
            System.out.println("2. Új állat hozzáadása");
            System.out.println("3. Állat áthelyezése");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        animalService.getAllAnimals().forEach(System.out::println);
                        break;
                    case "2":
                        System.out.print("Állat neve: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Faj: ");
                        String species = scanner.nextLine().trim();
                        System.out.print("Fajta: ");
                        String breed = scanner.nextLine().trim();
                        System.out.print("Életkor: ");
                        int age = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Neme: ");
                        String gender = scanner.nextLine().trim();
                        System.out.print("Bekerülés dátuma (YYYY-MM-DD): ");
                        String intakeDate = scanner.nextLine().trim();
                        System.out.print("Kiválasztott kennel ID: ");
                        String kennelIdInput = scanner.nextLine().trim();
                        Integer kennelId = kennelIdInput.isEmpty() ? null : Integer.parseInt(kennelIdInput);

                        animalService.addAnimal(name, species, breed, age, gender, intakeDate, kennelId);
                        break;
                    case "3":
                        System.out.print("Áthelyezendő állat ID: ");
                        int animalId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Új kennel ID: ");
                        int newKennelId = Integer.parseInt(scanner.nextLine().trim());
                        animalService.placeAnimalInKennel(animalId, newKennelId);
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Érvénytelen választás.");
                }
            } catch (Exception e) {
                System.out.println("Hiba: " + e.getMessage());
            }
        }
    }
    private void handleHealthRecords(Scanner scanner) { 
        while (true) {
            System.out.println("\n--- Egészségügyi rekordok kezelése ---");
            System.out.println("1. Rekordok listázása");
            System.out.println("2. Új rekord hozzáadása");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        System.out.println("Egészségügyi rekordok listázása (TODO)");
                        healthRecordService.getAllHealthRecords().forEach(System.out::println);
                        break;
                    case "2":
                        System.out.print("Állat ID: ");
                        int animalId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Leírás: ");
                        String description = scanner.nextLine().trim();
                        System.out.print("Dátum (YYYY-MM-DD): ");
                        String date = scanner.nextLine().trim();
                        healthRecordService.addHealthRecord(animalId, date, description, currentCaretaker.getName());
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Érvénytelen választás.");
                }
            } catch (Exception e) {
                System.out.println("Hiba: " + e.getMessage());
            }
        }
    }
    private void handleApplications(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Örökbefogadási kérelmek kezelése ---");
            System.out.println("1. Kérelmek listázása");
            System.out.println("2. Kérelem elfogadása/elutasítása");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        adoptionService.getAllApplications().forEach(System.out::println);
                        break;
                    case "2":
                        System.out.print("Kérelem ID: ");
                        int applicationId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Elfogadás (true/false): ");
                        boolean accepted = Boolean.parseBoolean(scanner.nextLine().trim());
                        adoptionService.reviewApplication(applicationId, accepted);
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Érvénytelen választás.");
                }
            } catch (Exception e) {
                System.out.println("Hiba: " + e.getMessage());
            }
        }
    }
    private void handleProbation(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Próbaidő kezelése ---");
            System.out.println("1. Próbaidőre helyezett állatok listázása");
            System.out.println("2. Próbaidő lezárása");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        probationService.getAnimalsOnProbation().forEach(System.out::println);
                        break;
                    case "2":
                        System.out.print("Állat ID: ");
                        int animalId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Próbaidő sikeres volt? (true/false): ");
                        boolean successful = Boolean.parseBoolean(scanner.nextLine().trim());
                        System.out.print("Visszahelyezendő kennel ID (ha sikertelen): ");
                        String returnKennelIdStr = scanner.nextLine().trim();
                        int returnKennelId = returnKennelIdStr.isEmpty() ? 0 : Integer.parseInt(returnKennelIdStr);
                        probationService.endProbation(animalId, successful, returnKennelId);
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Érvénytelen választás.");
                }
            } catch (Exception e) {
                System.out.println("Hiba: " + e.getMessage());
            }
        }
    }
}