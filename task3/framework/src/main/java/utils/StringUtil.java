package utils;

public class StringUtil {
    private StringUtil() {}

    public static int getInt(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }
}
