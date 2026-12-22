record Product(int id, String name, double price) {
}

public class Java_22_12_2026_Q2 {
    public static void main(String[] args) {

        Product product = new Product(101, "Laptop", 55000.0);

        System.out.println("Product ID: " + product.id());
        System.out.println("Product Name: " + product.name());
        System.out.println("Product Price: " + product.price());
    }
}
