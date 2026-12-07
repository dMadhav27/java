
import java.util.StringTokenizer;

public class Java_07_12_2026_Q2 {

    public static void main(String[] args) {

        String sentence = "Java is simple and powerful";

        StringTokenizer st =
            new StringTokenizer(sentence);

        System.out.println("Word Count: " + st.countTokens());
    }
}
