import java.util.concurrent.CompletableFuture;

public class Java_30_12_2026_Q1 {
    public static void main(String[] args) {

        CompletableFuture<Integer> task1 =
            CompletableFuture.supplyAsync(() -> 100);

        CompletableFuture<Integer> task2 =
            CompletableFuture.supplyAsync(() -> 200);

        CompletableFuture<Integer> result =
            task1.thenCombine(task2, (a, b) -> a + b);

        System.out.println("First Result: " + task1.join());
        System.out.println("Second Result: " + task2.join());
        System.out.println("Combined Result: " + result.join());
    }
}
