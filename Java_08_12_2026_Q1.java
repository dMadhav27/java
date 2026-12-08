
import java.util.ArrayDeque;

public class Java_08_12_2026_Q1 {

    public static void main(String[] args) {

        ArrayDeque<String> history = new ArrayDeque<>();

        history.push("google.com");
        history.push("youtube.com");
        history.push("github.com");

        System.out.println("Current Page: " + history.peek());

        String previousPage = history.pop();

        System.out.println("Back to: " + history.peek());
        System.out.println("Closed Page: " + previousPage);
    }
}
