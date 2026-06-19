import java.util.*;

public class switchEx{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Number: ");
        int fn = sc.nextInt();
        System.out.println("Enter Second Number: ");
        int sn = sc.nextInt();
        System.out.println("Enter Operator: ");
        char opr = sc.next().charAt(0);

        switch(opr){
            case '+':
                System.out.println("Addition: "+(fn+sn));
                break;
            case '-':
                System.out.println("Subtraction: "+(fn-sn));
                break;
            case '*':
                System.out.println("Multiplication: "+(fn*sn));
                break;
            case '/':
                System.out.println("Division: "+(fn/sn));
                break;
            case '%':
                System.out.println("Modulas: "+(fn%sn));
                break;
            default:
                System.out.println("Enter Valid Operator");
        }
    }
}