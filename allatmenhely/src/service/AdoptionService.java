package service;

import model.Application;
import model.ShelterData;
import java.time.LocalDate;
import java.util.List;

public class AdoptionService {
    private final ShelterData data;
    private final AnimalService animalService;

    public AdoptionService(ShelterData data, AnimalService animalService) {
        this.data = data;
        this.animalService = animalService;
    }

    public List<Application> getAllApplications() { throw new UnsupportedOperationException("TODO"); }

    public Application submitApplication(int adopterId, int animalId, LocalDate date) {
        // TODO: egy jelentkező ugyanarra az állatra csak egyszer jelentkezhet
        throw new UnsupportedOperationException("TODO");
    }

    public void reviewApplication(int applicationId, boolean approve) {
        // TODO: elfogadásnál az állat próbaidőre kerül (kennelId = null)
    }

    public void closeProbation(int animalId, boolean success, Integer returnKennelId, LocalDate adoptionDate) {
        // TODO: sikeres -> "örökbe fogadott" + adoptionDate; sikertelen -> animalService.placeAnimalInKennel + "örökbefogadható"
    }
}