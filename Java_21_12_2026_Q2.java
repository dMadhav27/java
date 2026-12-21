public class Java_21_12_2026_Q2 {
    public static void main(String[] args) {

        int[] original = {10, 20, 30, 40, 50, 60};

        int[] copied = new int[3];

        System.arraycopy(original, 2, copied, 0, 3);

        System.out.println("Copied Elements:");

        for (int num : copied) {
            System.out.println(num);
        }
    }
}
