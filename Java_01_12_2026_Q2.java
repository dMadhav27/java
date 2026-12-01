
enum TrafficLight {
    RED, YELLOW, GREEN
}

public class Java_01_12_2026_Q2 {

    public static void main(String[] args) {

        TrafficLight signal = TrafficLight.RED;

        switch (signal) {

            case RED:
                System.out.println("Stop");
                break;

            case YELLOW:
                System.out.println("Get Ready");
                break;

            case GREEN:
                System.out.println("Go");
                break;
        }
    }
}
