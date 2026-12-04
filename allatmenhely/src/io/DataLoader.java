// src/io/JsonDataLoader.java
package io;

import Core.ShelterData;
import java.nio.file.Path;

public class DataLoader{
    private final Path filePath;
    private final DataValidator validator;

    public JsonDataLoader(Path filePath, DataValidator validator) {
        this.filePath = filePath;
        this.validator = validator;
    }

    @Override
    public ShelterData load() {
        // TODO: JSON beolvasása Gson-nal, majd validator.validate(data) meghívása
        throw new UnsupportedOperationException("TODO");
    }
}