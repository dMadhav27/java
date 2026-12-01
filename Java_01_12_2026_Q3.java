
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class Java_01_12_2026_Q3 {

    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("student.txt");

            writer.write("Name: Madhav\n");
            writer.write("Course: Core Java\n");
            writer.write("Marks: 90");

            writer.close();

            System.out.println("File written successfully.");

            FileReader reader = new FileReader("student.txt");

            int ch;

            System.out.println("\nFile Contents:");

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("File operation failed.");
        }
    }
}
