package utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class JsonReader {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static <T> T readJson(String resourcePath, Class<T> clazz) {
        try (InputStream is = JsonReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) throw new RuntimeException("Ресурс не найден: " + resourcePath);
            return objectMapper.readValue(is, clazz);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения файла JSON: " + resourcePath, e);
        }
    }
}
