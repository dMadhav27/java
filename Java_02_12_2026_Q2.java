
import java.util.ArrayList;

public class Java_02_12_2026_Q2 {

    public static void main(String[] args) {

        ArrayList<String> cities = new ArrayList<>();

        cities.add("Nagpur");
        cities.add("Pune");
        cities.add("Mumbai");
        cities.add("Wardha");
        cities.add("Nashik");

        System.out.println("City Names:");

        for (String city : cities) {
            System.out.println(city);
        }
    }
}
