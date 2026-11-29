
class Student {

    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class Java_30_11_2026_Q3 {

    public static void main(String[] args) {

        Student[] students = {
            new Student("Amit", 78),
            new Student("Rahul", 92),
            new Student("Neha", 85)
        };

        Student highest = students[0];

        for (int i = 1; i < students.length; i++) {

            if (students[i].marks > highest.marks) {
                highest = students[i];
            }
        }

        System.out.println("Topper: " + highest.name);
        System.out.println("Marks: " + highest.marks);
    }
}
