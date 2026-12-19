import java.util.*;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class Java_19_12_2026_Q1 {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Rahul", 30000));
        employees.add(new Employee("Amit", 25000));
        employees.add(new Employee("Neha", 40000));

        employees.sort(Comparator.comparingInt(e -> e.salary));

        for (Employee e : employees) {
            System.out.println(e.name + " - " + e.salary);
        }
    }
}
