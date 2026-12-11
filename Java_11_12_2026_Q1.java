
public class Java_11_12_2026_Q1 {

    public static void main(String[] args) {

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int sum = 0;
        int position = 0;

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                if (position % 2 == 0) {
                    sum += matrix[i][j];
                }

                position++;
            }
        }

        System.out.println("Alternate Elements Sum: " + sum);
    }
}
