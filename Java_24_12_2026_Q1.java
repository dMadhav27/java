import java.time.LocalTime;
import java.time.Duration;

public class Java_24_12_2026_Q1 {
    public static void main(String[] args) {

        LocalTime start = LocalTime.of(9, 30);
        LocalTime end = LocalTime.of(14, 45);

        Duration difference = Duration.between(start, end);

        System.out.println("Start Time: " + start);
        System.out.println("End Time: " + end);
        System.out.println("Total Hours: " + difference.toHours());
        System.out.println("Total Minutes: " + difference.toMinutes());
    }
}
