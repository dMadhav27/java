
class Product {

    static int count = 0;

    Product() {
        count++;
    }
}

public class Java_02_12_2026_Q1 {

    public static void main(String[] args) {

        Product p1 = new Product();
        Product p2 = new Product();
        Product p3 = new Product();
        Product p4 = new Product();

        System.out.println("Total Products: " + Product.count);
    }
}
