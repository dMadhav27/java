
import java.util.HashSet;

public class Java_03_12_2026_Q2 {

    public static void main(String[] args) {

        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20);
        numbers.add(10);

        System.out.println("Unique Numbers: " + numbers);
        System.out.println("Total Elements: " + numbers.size());
    }
}
