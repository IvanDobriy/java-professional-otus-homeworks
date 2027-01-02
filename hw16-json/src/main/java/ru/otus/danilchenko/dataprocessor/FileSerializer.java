package ru.otus.danilchenko.dataprocessor;

import tools.jackson.databind.ObjectMapper;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.Map;
import java.util.Objects;

public class FileSerializer implements Serializer {
    private final ObjectMapper objectMapper;
    private final Path path;

    public FileSerializer(String fileName) {
        path = Path.of(Objects.requireNonNull(fileName));
        objectMapper = new ObjectMapper();
    }

    @Override
    public void serialize(Map<String, Double> data) {
        // формирует результирующий json и сохраняет его в файл
       byte[] bytes =  objectMapper.writer().writeValueAsBytes(data);
       try(OutputStream fileOutputStream = new BufferedOutputStream(new FileOutputStream(path.toFile()))){
            fileOutputStream.write(bytes);
       }catch (Exception e){
           throw new FileProcessException(e);
       }
    }
}
