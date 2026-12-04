package ui;

import Core.Adopter;
import Core.Caretaker;
import Core.ShelterData;
import service.AdoptionService;
import service.AnimalService;
import service.InfrastructureService;
import service.StatisticsService;
import java.util.Scanner;

public class ConsoleUI {
    private final ShelterData data;
    private final InfrastructureService infrastructureService;
    private final AnimalService animalService;
    private final AdoptionService adoptionService;
    private final StatisticsService statisticsService;
    private final Scanner scanner;

    public ConsoleUI(ShelterData data, InfrastructureService infrastructureService,
                     AnimalService animalService, AdoptionService adoptionService,
                     StatisticsService statisticsService) {
        this.data = data;
        this.infrastructureService = infrastructureService;
        this.animalService = animalService;
        this.adoptionService = adoptionService;
        this.statisticsService = statisticsService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        // TODO: szerepkör kiválasztása -> megfelelő RoleMenu példányosítása -> menu.show(scanner)
    }

    private Caretaker selectCaretaker() { throw new UnsupportedOperationException("TODO"); }
    private Adopter selectAdopter() { throw new UnsupportedOperationException("TODO"); }
}