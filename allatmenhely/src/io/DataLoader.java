package io;

import Core.ShelterData;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

public class DataLoader {
    private final String filePath;
    private final DataValidator validator;

    public DataLoader(String filePath, DataValidator validator) {
        this.filePath = filePath;
        this.validator = validator;
    }

    public ShelterData load() {
        Gson gson = new Gson();

        try (Reader reader = Files.newBufferedReader(Path.of(this.filePath))) {
            ShelterData data = gson.fromJson(reader, ShelterData.class);

            if (data == null) {
                throw new RuntimeException("JSON file üres: " + this.filePath);
            }
            if (this.validator != null) {
                this.validator.validate(data);
            }
            
            return data;
        } catch (IOException | JsonParseException e) {
            throw new RuntimeException("Fájl nem olvasható: " + this.filePath, e);
        }
    }
}