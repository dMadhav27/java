
import java.util.Random;

public class Java_09_12_2026_Q2 {

    public static void main(String[] args) {

        Random random = new Random();

        int otp = 100000 + random.nextInt(900000);

        System.out.println("Your OTP: " + otp);
    }
}
