package UI;

import service.InfrastructureService;
import service.StatisticsService;
import java.util.Scanner;

public class AdminMenu implements RoleMenu {
    private final InfrastructureService infrastructureService;
    private final StatisticsService statisticsService;

    public AdminMenu(InfrastructureService infrastructureService, StatisticsService statisticsService) {
        this.infrastructureService = infrastructureService;
        this.statisticsService = statisticsService;
    }

    @Override
    public void show(Scanner scanner) {
        while (true) {
            System.out.println("\n=== Adminisztrátor menü ===");
            System.out.println("1. Szektorok kezelése");
            System.out.println("2. Kennelek kezelése");
            System.out.println("3. Statisztikák megtekintése");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    handleSectors(scanner);
                    break;
                case "2":
                    handleKennels(scanner);
                    break;
                case "3":
                    handleStatistics(scanner);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Érvénytelen választás.");
            }
        }
    }

    private void handleSectors(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Szektorok kezelése ---");
            System.out.println("1. Szektorok listázása");
            System.out.println("2. Új szektor hozzáadása");
            System.out.println("3. Szektor módosítása");
            System.out.println("4. Szektor deaktiválása");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        infrastructureService.getAllSectors().forEach(System.out::println);
                        break;
                    case "2":
                        System.out.print("Szektor neve: ");
                        String name = scanner.nextLine().trim();
                        infrastructureService.addSector(name);
                        System.out.println("Szektor sikeresen létrehozva.");
                        break;
                    case "3":
                        System.out.print("Módosítandó szektor ID: ");
                        int sectorIdToModify = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Új szektor neve: ");
                        String newName = scanner.nextLine().trim();
                        infrastructureService.updateSector(sectorIdToModify, newName);
                        System.out.println("Szektor neve módosítva.");
                        break;
                    case "4":
                        System.out.print("Deaktiválandó szektor ID: ");
                        int sectorId = Integer.parseInt(scanner.nextLine().trim());
                        infrastructureService.deactivateSector(sectorId);
                        System.out.println("Szektor deaktiválva.");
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

    private void handleKennels(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Kennelek kezelése ---");
            System.out.println("1. Kennelek listázása");
            System.out.println("2. Új kennel hozzáadása");
            System.out.println("3. Kennel deaktiválása");
            System.out.println("4. Kennel adatainak módosítása");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        infrastructureService.getAllKennels().forEach(System.out::println);
                        break;
                    case "2":
                        System.out.print("Szektor ID: ");
                        int sectorId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Kutya vagy macska: ");
                        String animalType = scanner.nextLine().trim();
                        System.out.print("Kapacitás: ");
                        int capacity = Integer.parseInt(scanner.nextLine().trim());
                        System.out.println("Kennel id: ");
                        int newKennelId = Integer.parseInt(scanner.nextLine().trim());
                        infrastructureService.addKennel(sectorId, newKennelId, animalType, capacity);
                        System.out.println("Kennel sikeresen létrehozva.");
                        break;
                    case "3":
                        System.out.print("Deaktiválandó kennel ID: ");
                        int kennelId = Integer.parseInt(scanner.nextLine().trim());
                        infrastructureService.deactivateKennel(kennelId);
                        System.out.println("Kennel deaktiválva.");
                        break;
                    case "4":
                        System.out.print("Módosítandó kennel ID: ");
                        int modifyKennelId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Új kutya vagy macska: ");
                        String newAnimalType = scanner.nextLine().trim();
                        System.out.print("Új kapacitás: ");
                        int newCapacity = Integer.parseInt(scanner.nextLine().trim());
                        infrastructureService.updateKennel(modifyKennelId, newAnimalType, newCapacity);
                        System.out.println("Kennel adatai módosítva.");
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

    private void handleStatistics(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Statisztikák ---");
            System.out.println("1. Befogadott állatok statisztikák");
            System.out.println("2. Örökbefogadott állatok statisztikái");
            System.out.println("0. Vissza");
            System.out.print("Választás: ");

            String choice = scanner.nextLine().trim();
            if (choice.equals("0")) {
                return;
            }
            if (!choice.equals("1") && !choice.equals("2")) {
                System.out.println("Érvénytelen választás.");
                continue;
            }

            System.out.print("Kérem adja meg a kezdő dátumot (YYYY-MM-DD): ");
            String fromDate = scanner.nextLine().trim();
            System.out.print("Kérem adja meg a záró dátumot (YYYY-MM-DD): ");
            String toDate = scanner.nextLine().trim();

            try {
                if (choice.equals("1")) {
                    System.out.println(statisticsService.getIncomingStat(fromDate, toDate));
                } else {
                    System.out.println(statisticsService.getAdoptedStats(fromDate, toDate));
                }
            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("Hiba: Érvénytelen dátumformátum (helyes: YYYY-MM-DD).");
            } catch (Exception e) {
                System.out.println("Hiba: " + e.getMessage());
            }
        }
    }
}