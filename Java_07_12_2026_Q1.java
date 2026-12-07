
import java.util.PriorityQueue;

public class Java_07_12_2026_Q1 {

    public static void main(String[] args) {

        PriorityQueue<Integer> tasks = new PriorityQueue<>();

        tasks.add(4);
        tasks.add(1);
        tasks.add(3);
        tasks.add(2);

        System.out.println("Task Order:");

        while (!tasks.isEmpty()) {
            System.out.println(tasks.poll());
        }
    }
}
