package service;

import Core.Animal;
import Core.ShelterData;
import Core.STATUS_ANIMAL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProbationService {
    private final ShelterData data;
    private final AnimalService animalService;

    public ProbationService(ShelterData data, AnimalService animalService) {
        this.data = data;
        this.animalService = animalService;
    }

    public List<Animal> getAnimalsOnProbation() {
        List<Animal> result = new ArrayList<>();
        for (Animal animal : data.getAnimals()) {
            if (STATUS_ANIMAL.PROBAIDON.equals(animal.getStatus())) {
                result.add(animal);
            }
        }
        return result;
    }

    public void endProbation(int animalId, boolean successful, Integer returnKennelId) {
        endProbation(animalId, successful, returnKennelId, LocalDate.now());
    }

    public void endProbation(int animalId, boolean successful, Integer returnKennelId, LocalDate adoptionDate) {
        Animal animal = animalService.getAnimalById(animalId);
        if (animal == null) {
            throw new IllegalArgumentException("Nem létező állat azonosító: " + animalId);
        }
        if (!STATUS_ANIMAL.PROBAIDON.equals(animal.getStatus())) {
            throw new IllegalArgumentException("Ez az állat jelenleg nincs próbaidőn.");
        }

        if (successful) {
            if (adoptionDate == null) {
                throw new IllegalArgumentException("Az örökbefogadás dátuma kötelező.");
            }
            animal.setStatus(STATUS_ANIMAL.OROKBEFOGADOTT);
            animal.setAdoptionDate(adoptionDate.toString());
            animal.setKennelId(null);
        } else {
            if (returnKennelId == null) {
                throw new IllegalArgumentException("Sikertelen próbaidő esetén meg kell adni egy kennelt.");
            }
            animalService.placeAnimalInKennel(animalId, returnKennelId);
            animal.setStatus(STATUS_ANIMAL.OROKBEFOGADHATO);
        }
    }
}