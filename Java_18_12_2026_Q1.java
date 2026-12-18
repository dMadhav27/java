public class Java_18_12_2026_Q1 {
    public static void main(String[] args) {

        int[] numbers = {4, 7, 2, 4, 2, 9, 7};

        int result = 0;

        for (int num : numbers) {
            result = result ^ num;
        }

        System.out.println("Unique element: " + result);
    }
}
