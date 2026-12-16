
import java.util.Optional;

public class Java_16_12_2026_Q2 {

    public static void main(String[] args) {

        Optional<String> name = Optional.empty();

        String result = name.orElse("Name Not Available");

        System.out.println("Result: " + result);
    }
}
