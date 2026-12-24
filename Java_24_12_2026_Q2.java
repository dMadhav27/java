import java.util.Objects;

public class Java_24_12_2026_Q2 {
    public static void main(String[] args) {

        String password1 = new String("Java123");
        String password2 = new String("Java123");

        if (Objects.equals(password1, password2)) {
            System.out.println("Both passwords are equal.");
        } else {
            System.out.println("Passwords are different.");
        }
    }
}
