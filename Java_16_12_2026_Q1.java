
import java.util.Arrays;
import java.util.List;

public class Java_16_12_2026_Q1 {

    public static void main(String[] args) {

        List<Integer> salaries = Arrays.asList(
            25000, 40000, 35000, 28000, 50000
        );

        System.out.println("Salaries Above 30000:");

        salaries.stream()
                .filter(salary -> salary > 30000)
                .forEach(System.out::println);
    }
}
