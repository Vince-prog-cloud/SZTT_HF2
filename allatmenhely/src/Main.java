import io.DataLoader;
import io.DataValidator;
import Core.ShelterData;
import service.AdoptionService;
import service.AnimalService;
import service.InfrastructureService;
import service.StatisticsService;
import service.HealthRecordService;
import service.ProbationService;
import UI.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        DataValidator validator = new DataValidator();
        DataLoader loader = new DataLoader("src/test_data.json", validator);

        try {
            ShelterData data = loader.load();

            InfrastructureService infrastructureService = new InfrastructureService(data);
            AnimalService animalService = new AnimalService(data);
            AdoptionService adoptionService = new AdoptionService(data, animalService);
            StatisticsService statisticsService = new StatisticsService(data);
            HealthRecordService healthRecordService = new HealthRecordService(data);
            ProbationService probationService = new ProbationService(data, animalService);

            ConsoleUI ui = new ConsoleUI(data, infrastructureService, animalService, adoptionService, statisticsService, healthRecordService, probationService);
            ui.start();
        } catch (Exception e) {
            System.err.println("Hiba az indítás során: " + e.getMessage());
        }
    }
}