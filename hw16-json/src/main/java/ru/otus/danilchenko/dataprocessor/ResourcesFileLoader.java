package ru.otus.danilchenko.dataprocessor;

import ru.otus.danilchenko.model.Measurement;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;


public class ResourcesFileLoader implements Loader {

    private final Path path;
    private final ObjectMapper objectMapper;

    public ResourcesFileLoader(String fileName) {
        try{
            path = Path.of(getClass().getClassLoader().getResource(Objects.requireNonNull(fileName)).toURI());
        } catch (Exception e) {
            throw new FileProcessException(e);
        }


        objectMapper = new ObjectMapper();
    }

    @Override
    public List<Measurement> load() {
        // читает файл, парсит и возвращает результат
        List<Measurement> result;
        try (InputStream inputStream = new BufferedInputStream(new FileInputStream(path.toFile()))) {
           result =  objectMapper.readValue(inputStream, new TypeReference<List<Measurement>>(){});
        } catch (Exception e) {
            throw new FileProcessException(e);
        }
        return result;
    }
}
