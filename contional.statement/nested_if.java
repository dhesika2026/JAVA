import java.util.*;

public class nested_if{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Your Country: ");
        String country = sc.nextLine();

        if(age >= 18){
            if(country.equals("India")){
                System.out.println("You are eligible for Vote");
            }
            else{
                System.out.println("You are not Eligible for Vote");
            }
        }
        else{
            System.out.println("You are not Eligible for Vote");
        }
    }
}