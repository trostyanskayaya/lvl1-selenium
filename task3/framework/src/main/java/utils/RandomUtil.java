package utils;

import java.util.UUID;

public class RandomUtil {
    private RandomUtil() {
    }

    public static String randomStr() {
        return UUID.randomUUID().toString();
    }

    public static int randomInt(int min, int max) {
        return min + (int) (Math.random() * (max - min + 1));
    }
}
