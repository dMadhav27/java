
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Java_05_12_2026_Q1 {

    public static void main(String[] args) {

        LocalDate date1 = LocalDate.of(2026, 12, 1);
        LocalDate date2 = LocalDate.of(2026, 12, 5);

        long days = ChronoUnit.DAYS.between(date1, date2);

        System.out.println("Days Between: " + days);
    }
}
