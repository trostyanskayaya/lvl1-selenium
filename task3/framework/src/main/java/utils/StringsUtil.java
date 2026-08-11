package utils;

public class StringsUtil {
    private StringsUtil() {
    }

    public static int extractInt(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }

    public static double extractDouble(String text) {
        return Double.parseDouble(text.replaceAll("[^0-9.]", ""));
    }

    public static String trimToNumber(String text) {
        return text.replaceAll("[^0-9.]", "");
    }
}
