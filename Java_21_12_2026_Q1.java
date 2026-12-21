import java.text.DecimalFormat;

public class Java_21_12_2026_Q1 {
    public static void main(String[] args) {

        double amount = 1256789.456;

        DecimalFormat format = new DecimalFormat("#,##,##0.00");

        System.out.println("Original Amount: " + amount);
        System.out.println("Formatted Amount: " + format.format(amount));
    }
}
