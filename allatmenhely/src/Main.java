import io.DataLoader;
import io.DataValidator;
import io.JsonDataLoader;
import Core.ShelterData;
import service.AdoptionService;
import service.AnimalService;
import service.InfrastructureService;
import service.StatisticsService;
import ui.ConsoleUI;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        DataValidator validator = new DataValidator();
        DataLoader loader = new JsonDataLoader(Path.of("data.json"), validator);

        try {
            ShelterData data = loader.load();

            InfrastructureService infrastructureService = new InfrastructureService(data);
            AnimalService animalService = new AnimalService(data);
            AdoptionService adoptionService = new AdoptionService(data, animalService);
            StatisticsService statisticsService = new StatisticsService(data);

            ConsoleUI ui = new ConsoleUI(data, infrastructureService, animalService, adoptionService, statisticsService);
            ui.start();
        } catch (Exception e) {
            System.err.println("Hiba az indítás során: " + e.getMessage());
        }
    }
}