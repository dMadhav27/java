
import java.util.BitSet;

public class Java_09_12_2026_Q1 {

    public static void main(String[] args) {

        BitSet employee1 = new BitSet();
        BitSet employee2 = new BitSet();

        employee1.set(1);
        employee1.set(3);
        employee1.set(5);

        employee2.set(2);
        employee2.set(3);
        employee2.set(5);

        employee1.and(employee2);

        System.out.println("Common Slots:");

        for (int i = employee1.nextSetBit(0);
             i >= 0;
             i = employee1.nextSetBit(i + 1)) {

            System.out.println("Slot " + i);
        }
    }
}
