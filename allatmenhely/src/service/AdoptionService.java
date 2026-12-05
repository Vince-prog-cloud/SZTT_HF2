package service;

import Core.Adopter;
import Core.Animal;
import Core.Application;
import Core.ShelterData;
import Core.STATUS;
import Core.STATUS_ANIMAL;
import java.time.LocalDate;
import java.util.List;

public class AdoptionService {
    private final ShelterData data;
    private final AnimalService animalService;

    public AdoptionService(ShelterData data, AnimalService animalService) {
        this.data = data;
        this.animalService = animalService;
    }

    public List<Application> getAllApplications() {
        return data.getApplications();
    }

    public Application getApplicationById(int applicationId) {
        for (Application app : data.getApplications()) {
            if (app.getId() == applicationId) {
                return app;
            }
        }
        return null;
    }

    public Application submitApplication(int adopterId, int animalId, LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("A jelentkezés dátuma kötelező.");
        }
        if (!adopterExists(adopterId)) {
            throw new IllegalArgumentException("Nem létező örökbefogadó azonosító: " + adopterId);
        }

        Animal animal = animalService.getAnimalById(animalId);
        if (animal == null) {
            throw new IllegalArgumentException("Nem létező állat azonosító: " + animalId);
        }
        if (!STATUS_ANIMAL.OROKBEFOGADHATO.equals(animal.getStatus())) {
            throw new IllegalArgumentException("Ez az állat jelenleg nem örökbefogadható.");
        }

        for (Application existing : data.getApplications()) {
            if (existing.getAdopterId() == adopterId && existing.getAnimalId() == animalId) {
                throw new IllegalArgumentException("Ez a jelentkező már jelentkezett erre az állatra.");
            }
        }

        int maxId = 0;
        for (Application app : data.getApplications()) {
            if (app.getId() > maxId) {
                maxId = app.getId();
            }
        }

        Application newApp = new Application(maxId + 1, animalId, adopterId, date.toString(), STATUS.ELBIRALAS_ALATT);
        data.getApplications().add(newApp);
        return newApp;
    }

    public void reviewApplication(int applicationId, boolean approve) {
        Application app = getApplicationById(applicationId);
        if (app == null) {
            throw new IllegalArgumentException("Nem létező jelentkezés azonosító: " + applicationId);
        }
        if (!STATUS.ELBIRALAS_ALATT.equals(app.getStatus())) {
            throw new IllegalArgumentException("Ez a jelentkezés már el lett bírálva.");
        }

        if (approve) {
            Animal animal = animalService.getAnimalById(app.getAnimalId());
            if (animal == null) {
                throw new IllegalArgumentException("A jelentkezéshez tartozó állat nem található.");
            }
            if (!STATUS_ANIMAL.OROKBEFOGADHATO.equals(animal.getStatus())) {
                throw new IllegalArgumentException("Az állat jelenleg nem örökbefogadható státuszú.");
            }

            app.setStatus(STATUS.ELFOGADVA);
            animal.setStatus(STATUS_ANIMAL.PROBAIDON);
            animal.setKennelId(null);
        } else {
            app.setStatus(STATUS.ELUTASITVA);
        }
    }

    public void closeProbation(int animalId, boolean success, Integer returnKennelId, LocalDate adoptionDate) {
        Animal animal = animalService.getAnimalById(animalId);
        if (animal == null) {
            throw new IllegalArgumentException("Nem létező állat azonosító: " + animalId);
        }
        if (!STATUS_ANIMAL.PROBAIDON.equals(animal.getStatus())) {
            throw new IllegalArgumentException("Ez az állat jelenleg nincs próbaidőn.");
        }

        if (success) {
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

    private boolean adopterExists(int adopterId) {
        for (Adopter adopter : data.getAdopters()) {
            if (adopter.getId() == adopterId) {
                return true;
            }
        }
        return false;
    }
}