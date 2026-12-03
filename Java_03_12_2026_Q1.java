
class Laptop {

    String brand;
    int ram;

    Laptop() {
        this("Unknown", 8);
    }

    Laptop(String brand, int ram) {
        this.brand = brand;
        this.ram = ram;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ram + " GB");
    }
}

public class Java_03_12_2026_Q1 {

    public static void main(String[] args) {

        Laptop l1 = new Laptop();
        Laptop l2 = new Laptop("Dell", 16);

        l1.display();
        l2.display();
    }
}
