package utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateUtil {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MM/dd/yyyy");
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("MMMM dd, yyyy h:mm a", Locale.ENGLISH);
    private  DateUtil() {}

    public static LocalDateTime getDateTimeNow() {
        return LocalDateTime.now();
    }

    public static LocalDate getDateNow() {
        return LocalDate.now();
    }

    public static String format(LocalDate date) {
        return date.format(DATE_FORMATTER);
    }

    public static String format(LocalDateTime date) {
        return date.format(DATE_TIME_FORMATTER);
    }

    public static LocalDate leapDay() {
        LocalDate today = getDateNow();
        int year = today.getYear();
        while (true) {
            if (Year.isLeap(year)) {
                LocalDate leapDay = LocalDate.of(year, 2,29);
                if (!leapDay.isBefore(today)) {
                    return leapDay;
                }
            }
            year++;
        }
    }

    public static LocalDate parseDate(String date) {
        return LocalDate.parse(date, DATE_FORMATTER);
    }

    public static LocalDateTime parseDateTime(String date) {
        return LocalDateTime.parse(date, DATE_TIME_FORMATTER);
    }
}
