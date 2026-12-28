import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.Scanner;

public class Java_28_12_2026_Q1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        LocalDate date = LocalDate.of(year, month, day);

        DayOfWeek result = date.getDayOfWeek();

        System.out.println("Day of the week: " + result);

        sc.close();
    }
}
