import java.util.TreeSet;

public class Java_20_12_2026_Q1 {
    public static void main(String[] args) {

        TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        int target = 35;

        System.out.println("Floor: " + numbers.floor(target));
        System.out.println("Ceiling: " + numbers.ceiling(target));
    }
}
