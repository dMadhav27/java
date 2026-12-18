import java.math.BigDecimal;

public class Java_18_12_2026_Q2 {
    public static void main(String[] args) {

        BigDecimal salary = new BigDecimal("35000.50");
        BigDecimal bonus = new BigDecimal("2500.75");
        BigDecimal tax = new BigDecimal("3000.25");

        BigDecimal finalSalary = salary
                .add(bonus)
                .subtract(tax);

        System.out.println("Basic Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Tax: " + tax);
        System.out.println("Final Salary: " + finalSalary);
    }
}
