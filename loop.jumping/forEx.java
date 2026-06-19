import java.util.Scanner;

public class forEx{
    public static void main(String[] args){
    Scanner id=new Scanner(System.in);
    
    System.out.println("Enter your name:");
    String name=id.nextLine();
    for(int i=1; i<=10; i++){
        System.out.println(i+""+name);
    }
    }
}