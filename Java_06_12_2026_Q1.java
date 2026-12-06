
import java.util.TreeMap;

public class Java_06_12_2026_Q1 {

    public static void main(String[] args) {

        TreeMap<String, Integer> students = new TreeMap<>();

        students.put("Rahul", 85);
        students.put("Amit", 90);
        students.put("Neha", 78);
        students.put("Priya", 92);

        for (String name : students.keySet()) {
            System.out.println(name + " : " + students.get(name));
        }
    }
}
