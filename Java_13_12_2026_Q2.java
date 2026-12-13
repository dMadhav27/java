
import java.io.*;

class Student implements Serializable {

    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class Java_13_12_2026_Q2 {

    public static void main(String[] args) {

        try {
            Student s1 = new Student("Rahul", 90);

            ObjectOutputStream out =
                new ObjectOutputStream(
                    new FileOutputStream("student.dat")
                );

            out.writeObject(s1);
            out.close();

            ObjectInputStream in =
                new ObjectInputStream(
                    new FileInputStream("student.dat")
                );

            Student s2 = (Student) in.readObject();
            in.close();

            System.out.println("Name: " + s2.name);
            System.out.println("Marks: " + s2.marks);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
