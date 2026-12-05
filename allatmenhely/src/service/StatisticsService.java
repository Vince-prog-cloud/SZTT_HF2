package service;

import Core.Animal;
import Core.ShelterData;
import Core.STATUS_ANIMAL;
import java.time.LocalDate;

public class StatisticsService {
    private final ShelterData data;

    public StatisticsService(ShelterData data) {
        this.data = data;
    }

    public String getIncomingStat(String from, String to) {
        LocalDate fromDate = LocalDate.parse(from);
        LocalDate toDate = LocalDate.parse(to);
        if (fromDate.isAfter(toDate)) {
            throw new IllegalArgumentException("A kezdődátum nem lehet későbbi a záródátumnál.");
        }

        int dogs = 0;
        int cats = 0;

        for (Animal animal : data.getAnimals()) {
            if (animal.getIntakeDate() == null || animal.getIntakeDate().isBlank()) continue;

            LocalDate intakeDate = LocalDate.parse(animal.getIntakeDate());
            if (!intakeDate.isBefore(fromDate) && !intakeDate.isAfter(toDate)) {
                if ("kutya".equalsIgnoreCase(animal.getSpecies())) dogs++;
                else if ("macska".equalsIgnoreCase(animal.getSpecies())) cats++;
            }
        }

        return "Bekerült állatok - Kutyák: " + dogs + ", Macskák: " + cats;
    }

    public String getAdoptedStats(String from, String to) {
        LocalDate fromDate = LocalDate.parse(from);
        LocalDate toDate = LocalDate.parse(to);
        if (fromDate.isAfter(toDate)) {
            throw new IllegalArgumentException("A kezdődátum nem lehet későbbi a záródátumnál.");
        }

        int dogs = 0;
        int cats = 0;

        for (Animal animal : data.getAnimals()) {
            if (!STATUS_ANIMAL.OROKBEFOGADOTT.equals(animal.getStatus())) continue;
            if (animal.getAdoptionDate() == null || animal.getAdoptionDate().isBlank()) continue;

            LocalDate adoptionDate = LocalDate.parse(animal.getAdoptionDate());
            if (!adoptionDate.isBefore(fromDate) && !adoptionDate.isAfter(toDate)) {
                if ("kutya".equalsIgnoreCase(animal.getSpecies())) dogs++;
                else if ("macska".equalsIgnoreCase(animal.getSpecies())) cats++;
            }
        }

        return "Örökbefogadott állatok - Kutyák: " + dogs + ", Macskák: " + cats;
    }
}