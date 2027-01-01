import java.util.EnumMap;

enum Category {
    ELECTRONICS,
    CLOTHING,
    BOOKS
}

public class Java_01_01_2027_Q1 {
    public static void main(String[] args) {

        EnumMap<Category, Integer> inventory =
            new EnumMap<>(Category.class);

        inventory.put(Category.ELECTRONICS, 15);
        inventory.put(Category.CLOTHING, 25);
        inventory.put(Category.BOOKS, 40);

        for (Category category : inventory.keySet()) {
            System.out.println(category + ": " +
                               inventory.get(category));
        }
    }
}
