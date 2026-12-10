
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Java_10_12_2026_Q2 {

    public static void main(String[] args) {

        String sentence =
            "I purchased 3 books, 2 pens and 15 notebooks.";

        Pattern pattern = Pattern.compile("\\d+");

        Matcher matcher = pattern.matcher(sentence);

        System.out.println("Numbers Found:");

        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
