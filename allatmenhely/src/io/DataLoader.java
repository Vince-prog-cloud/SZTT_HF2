package io;

import model.ShelterData;
import java.nio.file.Path;

public class DataLoader {
    private final Path filePath;
    private final DataValidator validator;

    public DataLoader(Path filePath, DataValidator validator) {
        this.filePath = filePath;
        this.validator = validator;
    }

    public ShelterData load() {
        // TODO: JSON beolvasása a filePath-ról (pl. Gson-nal) ShelterData objektumba
        // TODO: validator.validate(data) meghívása
        // TODO: data visszaadása (fájl- vagy validációs hiba esetén kivétel dobása)
        throw new UnsupportedOperationException("TODO");
    }
}