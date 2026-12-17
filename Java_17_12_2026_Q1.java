
import java.util.concurrent.*;

public class Java_17_12_2026_Q1 {

    public static void main(String[] args) {

        ScheduledExecutorService timer =
            Executors.newSingleThreadScheduledExecutor();

        final int[] count = {5};

        timer.scheduleAtFixedRate(() -> {

            if (count[0] > 0) {
                System.out.println(count[0]);
                count[0]--;
            } else {
                System.out.println("Time Up!");
                timer.shutdown();
            }

        }, 0, 1, TimeUnit.SECONDS);
    }
}
