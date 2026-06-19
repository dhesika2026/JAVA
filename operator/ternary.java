import java.util.*;

public class ternary{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int fn = sc.nextInt();
        System.out.println("Enter second number: ");
        int sn = sc.nextInt();

        String res = (fn>sn) ? fn+" is Greater" : sn+" is Greater OR both are Equal";

        System.out.println(res);
    }
}