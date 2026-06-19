import java.util.*;

public class whille_loop{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number for multiplication table: ");
        int n = sc.nextInt();

        int i = 1;
        while(i <= 10){
            System.out.printf("%d x %d = %d \n",i,n,(n*i));
            // System.out.println();
            i++;
        }
    }
}