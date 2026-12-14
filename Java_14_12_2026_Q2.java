
import java.util.StringJoiner;

public class Java_14_12_2026_Q2 {

    public static void main(String[] args) {

        StringJoiner names =
            new StringJoiner(", ", "[", "]");

        names.add("Amit");
        names.add("Rahul");
        names.add("Neha");

        System.out.println("Student Names: " + names);
    }
}
