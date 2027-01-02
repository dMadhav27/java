public class Java_02_01_2027_Q1 {
    public static void main(String[] args) {

        ClassLoader loader =
            Java_02_01_2027_Q1.class.getClassLoader();

        System.out.println("Current Class Loader: " + loader);

        System.out.println("Parent Class Loader: " +
            loader.getParent());
    }
}
