import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;

public class DifferenceBetweenDate {

    public static Duration durationBetweenTime(LocalTime localTime1, LocalTime localTime2) {
        return localTime1.isBefore(localTime2) ? Duration.between(localTime1, localTime2) : Duration.between(localTime2, localTime1);
    }

    public static Period periodBetweenDate(LocalDate date1, LocalDate date2) {
        return date1.isBefore(date2) ? Period.between(date1, date2) : Period.between(date2, date1);
    }

    public static Long numberOfHoursBetweenDateTime(LocalDateTime dateTime1, LocalDateTime dateTime2) {
        return dateTime1.isBefore(dateTime2) ? Duration.between(dateTime1, dateTime2).toHours() : Duration.between(dateTime2, dateTime1).toHours();
    }

}
