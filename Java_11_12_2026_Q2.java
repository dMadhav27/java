
public class Java_11_12_2026_Q2 {

    public static void main(String[] args) {

        String a = "125";
        String b = "45.75";
        String c = "true";

        Integer number = Integer.valueOf(a);
        Double decimal = Double.valueOf(b);
        Boolean status = Boolean.valueOf(c);

        System.out.println("Integer: " + number);
        System.out.println("Double: " + decimal);
        System.out.println("Boolean: " + status);

        System.out.println("Integer Type: "
            + number.getClass().getSimpleName());

        System.out.println("Double Type: "
            + decimal.getClass().getSimpleName());

        System.out.println("Boolean Type: "
            + status.getClass().getSimpleName());
    }
}
