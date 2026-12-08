
import java.math.BigInteger;

public class Java_08_12_2026_Q2 {

    public static void main(String[] args) {

        BigInteger factorial = BigInteger.ONE;

        for (int i = 1; i <= 30; i++) {
            factorial = factorial.multiply(
                BigInteger.valueOf(i)
            );
        }

        System.out.println("30 Factorial: " + factorial);
    }
}
