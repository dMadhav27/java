import java.nio.ByteBuffer;

public class Java_01_01_2027_Q2 {
    public static void main(String[] args) {

        ByteBuffer buffer = ByteBuffer.allocate(12);

        buffer.putInt(101);
        buffer.putDouble(4500.75);

        buffer.flip();

        int id = buffer.getInt();
        double price = buffer.getDouble();

        System.out.println("Product ID: " + id);
        System.out.println("Product Price: " + price);
    }
}
