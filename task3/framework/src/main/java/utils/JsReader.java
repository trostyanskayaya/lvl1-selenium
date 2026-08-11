package utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class JsReader {
    public static String read(String scriptName) {
        try (InputStream is = JsReader.class.getClassLoader()
                .getResourceAsStream("js/" + scriptName)) {
            if (is == null) throw new RuntimeException("JS-скрипт не найден: " + scriptName);
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения JS-скрипта: " + scriptName, e);
        }
    }
}
