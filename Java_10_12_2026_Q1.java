
import java.util.LinkedHashMap;
import java.util.Map;

public class Java_10_12_2026_Q1 {

    public static void main(String[] args) {

        LinkedHashMap<Integer, String> products =
            new LinkedHashMap<>();

        products.put(101, "Keyboard");
        products.put(102, "Mouse");
        products.put(103, "Monitor");
        products.put(104, "Printer");

        System.out.println("Product Details:");

        for (Map.Entry<Integer, String> entry :
             products.entrySet()) {

            System.out.println(
                entry.getKey() + " - " + entry.getValue()
            );
        }
    }
}
