import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface DeveloperInfo {
    String name();
}

@DeveloperInfo(name = "Madhav")
class Project {
}

public class Java_31_12_2026_Q1 {
    public static void main(String[] args) {

        DeveloperInfo info =
            Project.class.getAnnotation(DeveloperInfo.class);

        System.out.println("Developer Name: " + info.name());
    }
}
