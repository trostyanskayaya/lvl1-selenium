package utils;

import java.nio.file.Paths;

public class PathUtil {
    private static final String BASE_DIR = System.getProperty("project.basedir",
            System.getProperty("user.dir"));

    private PathUtil() {}

    public static String resolve(String relativePath) {
        return Paths.get(BASE_DIR, relativePath).toAbsolutePath().toString();
    }
}
