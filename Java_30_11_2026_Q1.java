
class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

class Manager extends Employee {

    Manager(String name, double salary) {
        super(name, salary);
    }

    void displaySalary() {
        double total = salary + 5000;

        System.out.println("Employee: " + name);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Total Salary: " + total);
    }
}

public class Java_30_11_2026_Q1 {

    public static void main(String[] args) {

        Manager m = new Manager("Rahul", 30000);
        m.displaySalary();
    }
}
