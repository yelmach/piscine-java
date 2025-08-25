import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ParseDate {

    public static LocalDateTime parseIsoFormat(String stringDate) {
        if (stringDate == null) return null;

        return LocalDateTime.parse(stringDate);
    }

    public static LocalDate parseFullTextFormat(String stringDate) {
        if (stringDate == null) return null;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE d MMMM yyyy", Locale.FRENCH);
        return LocalDate.parse(stringDate, formatter);
    }

    public static LocalTime parseTimeFormat(String stringDate) {
        if (stringDate == null) return null;

        String normalized = stringDate.replace("heures du soir,", "PM").replace("heures du matin,", "AM");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh a mm 'minutes et' ss 'secondes'", Locale.FRENCH);

        return LocalTime.parse(normalized, formatter);
    }

}