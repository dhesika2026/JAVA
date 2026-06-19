import java.util.*;

public class UserInput{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter you Age:");
        int age = scanner.nextInt();
        System.out.println("User Age: "+age);
    }
}