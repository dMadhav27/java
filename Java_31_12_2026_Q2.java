import java.lang.reflect.*;

interface Greeting {
    void sayHello();
}

public class Java_31_12_2026_Q2 {
    public static void main(String[] args) {

        Greeting obj = (Greeting) Proxy.newProxyInstance(
            Greeting.class.getClassLoader(),
            new Class[]{Greeting.class},
            (proxy, method, arguments) -> {

                System.out.println("Method called: " + method.getName());
                System.out.println("Hello from Dynamic Proxy!");

                return null;
            }
        );

        obj.sayHello();
    }
}
