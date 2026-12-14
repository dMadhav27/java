
import java.util.ArrayList;
import java.util.Collections;

public class Java_14_12_2026_Q1 {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(25);
        numbers.add(10);
        numbers.add(40);
        numbers.add(15);
        numbers.add(30);

        Collections.sort(numbers,
            (a, b) -> b - a
        );

        System.out.println("Descending Order:");

        for (int n : numbers) {
            System.out.println(n);
        }
    }
}
