
import java.util.Stack;

public class Java_13_12_2026_Q1 {

    public static void main(String[] args) {

        Stack<Integer> numbers = new Stack<>();

        numbers.push(10);
        numbers.push(20);
        numbers.push(30);
        numbers.push(40);
        numbers.push(50);

        System.out.println("Reverse Order:");

        while (!numbers.isEmpty()) {
            System.out.println(numbers.pop());
        }
    }
}
