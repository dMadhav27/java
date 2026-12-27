public class Java_27_12_2026_Q1 {

    static double calculateBill(double... prices) {

        double total = 0;

        for (double price : prices) {
            total = total + price;
        }

        return total;
    }

    public static void main(String[] args) {

        double total = calculateBill(120.50, 250.00, 80.75, 49.25);

        System.out.println("Total Bill: Rs. " + total);
    }
}
