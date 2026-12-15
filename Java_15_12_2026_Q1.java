
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Java_15_12_2026_Q1 {

    public static void main(String[] args) {

        ZonedDateTime india =
            ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        ZonedDateTime london =
            india.withZoneSameInstant(
                ZoneId.of("Europe/London")
            );

        System.out.println("India Time: " + india);
        System.out.println("London Time: " + london);
    }
}
