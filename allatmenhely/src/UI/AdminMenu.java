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
    public void show(Scanner scanner) { /* TODO: fő ciklus */ }

    private void handleSectors(Scanner scanner) { /* TODO */ }
    private void handleKennels(Scanner scanner) { /* TODO */ }
    private void handleStatistics(Scanner scanner) { /* TODO */ }
}