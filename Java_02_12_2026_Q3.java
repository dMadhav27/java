
class Book implements Comparable<Book> {

    String title;
    double price;

    Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public int compareTo(Book other) {
        return Double.compare(this.price, other.price);
    }
}

public class Java_02_12_2026_Q3 {

    public static void main(String[] args) {

        Book b1 = new Book("Java Basics", 350);
        Book b2 = new Book("Core Java", 500);

        if (b1.compareTo(b2) > 0) {
            System.out.println(b1.title + " is more expensive");
        } else if (b1.compareTo(b2) < 0) {
            System.out.println(b2.title + " is more expensive");
        } else {
            System.out.println("Both books have equal price");
        }
    }
}
