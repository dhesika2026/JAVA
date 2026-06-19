import java.util.*;

public class emp{
    public static void main(String[] args){
        Scanner emp = new Scanner(System.in);
         
        System.out.println("Employee Number");
        int num = emp.nextInt();

        emp.nextLine();
        System.out.println("Employee Name:");
        String name = emp.nextLine();

        System.out.println("Employee Type: if permanent(True) or else(False)");
        boolean emptype = emp.nextBoolean();

        System.out.println("Employee Experience:");
        float empexp = emp.nextFloat();

        emp.nextLine();
        System.out.println("Employee City:");
        String empcity = emp.nextLine();

        System.out.println("Example Character");
        char a = emp.next().charAt(2);

        System.out.println("Employee Number: "+num);
        System.out.println("Employee Name:" +name);
        System.out.println("Employee Type: "+emptype);
        System.out.println("Employee Experience: "+empexp);
        System.out.println("Employee City: "+empcity);
        System.out.println("Character: "+a);
        
    }
}