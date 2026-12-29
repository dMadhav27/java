import java.util.ArrayList;
import java.util.Comparator;

public class Java_29_12_2026_Q1 {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Madhav");
        students.add("Raj");
        students.add("Amit");
        students.add("Sneha");
        students.add("Om");

        students.sort(
            Comparator.comparingInt(String::length)
                      .thenComparing(Comparator.naturalOrder())
        );

        System.out.println("Sorted Student Names:");

        for (String name : students) {
            System.out.println(name);
        }
    }
}
