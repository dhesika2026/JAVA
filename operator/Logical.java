import java.util.*;

public class Logical {
    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);

        System.out.print("Enter first boolean value (true/false): ");
        boolean n1 = m.nextBoolean();

        System.out.print("Enter second boolean value (true/false): ");
        boolean n2 = m.nextBoolean();

        System.out.println("n1 && n2 is " + (n1 && n2));
        System.out.println("n1 || n2 is " + (n1 || n2));
        System.out.println("!n1 is " + (!n1));
        System.out.println("!n2 is " + (!n2));

    }
}


