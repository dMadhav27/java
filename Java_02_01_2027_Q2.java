public class Java_02_01_2027_Q2 {

    static ThreadLocal<Integer> userId = new ThreadLocal<>();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            userId.set(101);
            System.out.println("Thread 1 User ID: " + userId.get());
        });

        Thread t2 = new Thread(() -> {
            userId.set(202);
            System.out.println("Thread 2 User ID: " + userId.get());
        });

        t1.start();
        t2.start();
    }
}
