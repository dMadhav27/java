
public class Java_06_12_2026_Q2 {

    public static void main(String[] args) {

        String phone = "9876543210";

        if (phone.matches("[0-9]{10}")) {
            System.out.println("Valid Phone Number");
        } else {
            System.out.println("Invalid Phone Number");
        }
    }
}
