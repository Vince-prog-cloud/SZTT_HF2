package UI;

import Core.Adopter;
import Core.Animal;
import Core.Application;
import service.AdoptionService;
import service.AnimalService;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class AdopterMenu implements RoleMenu {
    private final Adopter adopter;
    private final AnimalService animalService;
    private final AdoptionService adoptionService;

    public AdopterMenu(Adopter adopter, AnimalService animalService, AdoptionService adoptionService) {
        this.adopter = adopter;
        this.animalService = animalService;
        this.adoptionService = adoptionService;
    }

    @Override
    public void show(Scanner scanner) {
        while (true) {
            System.out.println("\n=== Örökbefogadó menü ===");
            System.out.println("1. Állatok böngészése");
            System.out.println("2. Örökbefogadási jelentkezések");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    handleAnimals(scanner);
                    break;
                case "2":
                    handleApplications(scanner);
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
            System.out.println("\n--- Állatok böngészése ---");
            System.out.println("1. Örökbefogadható állatok listázása");
            System.out.println("2. Keresés faj alapján");
            System.out.println("3. Keresés név alapján");
            System.out.println("4. Keresés életkor alapján");
            System.out.println("5. Állat adatlapjának megtekintése");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        printAnimals(adoptionService.getAdoptableAnimals());
                        break;
                    case "2":
                        System.out.print("Kutya vagy macska: ");
                        String species = scanner.nextLine().trim();
                        printAnimals(adoptionService.searchBySpecies(species));
                        break;
                    case "3":
                        System.out.print("Név (vagy részlete): ");
                        String name = scanner.nextLine().trim();
                        printAnimals(adoptionService.searchByName(name));
                        break;
                    case "4":
                        System.out.print("Minimum életkor: ");
                        int minAge = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Maximum életkor: ");
                        int maxAge = Integer.parseInt(scanner.nextLine().trim());
                        printAnimals(adoptionService.searchByAge(minAge, maxAge));
                        break;
                    case "5":
                        System.out.print("Állat ID: ");
                        int animalId = Integer.parseInt(scanner.nextLine().trim());
                        Animal animal = animalService.getAnimalById(animalId);
                        if (animal == null) {
                            System.out.println("Nem létező állat azonosító: " + animalId);
                        } else {
                            System.out.println(animal);
                        }
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Érvénytelen választás.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Hiba: Érvénytelen számformátum.");
            } catch (Exception e) {
                System.out.println("Hiba: " + e.getMessage());
            }
        }
    }

    private void handleApplications(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Örökbefogadási jelentkezések ---");
            System.out.println("1. Jelentkezés egy állatra");
            System.out.println("2. Saját jelentkezéseim");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        System.out.print("Állat ID: ");
                        int animalId = Integer.parseInt(scanner.nextLine().trim());
                        Application app = adoptionService.submitApplication(adopter.getId(), animalId, LocalDate.now());
                        System.out.println("Jelentkezés sikeresen rögzítve. (ID: " + app.getId() + ")");
                        break;
                    case "2":
                        List<Application> apps = adoptionService.getApplicationsByAdopter(adopter.getId());
                        if (apps.isEmpty()) {
                            System.out.println("Még nincs jelentkezése.");
                        } else {
                            apps.forEach(System.out::println);
                        }
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Érvénytelen választás.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Hiba: Érvénytelen számformátum.");
            } catch (Exception e) {
                System.out.println("Hiba: " + e.getMessage());
            }
        }
    }

    private void printAnimals(List<Animal> animals) {
        if (animals.isEmpty()) {
            System.out.println("Nincs a feltételeknek megfelelő örökbefogadható állat.");
        } else {
            animals.forEach(System.out::println);
        }
    }
}