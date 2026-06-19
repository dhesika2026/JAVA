import java.util.*;

public class std_res{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Mark");
        int mark = sc.nextInt();

        if(mark >= 50){
            System.out.println("You are Pass");
        }
        else{
            System.out.println("You are Fail");
        }
    }
}