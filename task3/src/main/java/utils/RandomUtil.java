package utils;

import java.util.UUID;

public class RandomUtil {
    private RandomUtil() {
    }

    public static String randomStr() {
        return UUID.randomUUID().toString();
    }
}
