import java.util.Properties;

public class Java_22_12_2026_Q1 {
    public static void main(String[] args) {

        Properties settings = new Properties();

        settings.setProperty("username", "Madhav");
        settings.setProperty("language", "Java");
        settings.setProperty("theme", "Dark");

        System.out.println("Username: " + settings.getProperty("username"));
        System.out.println("Language: " + settings.getProperty("language"));
        System.out.println("Theme: " + settings.getProperty("theme"));
    }
}
