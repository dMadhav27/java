
import java.util.Scanner;

public class Java_26_12_2026_Q1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        if (email.contains("@") && email.endsWith(".com")) {
            System.out.println("Valid Email Address");
        } else {
            System.out.println("Invalid Email Address");
        }

        sc.close();
    }
}
