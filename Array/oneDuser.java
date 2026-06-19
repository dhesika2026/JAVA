import java.util.*;

public class oneDuser{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Size of the array: ");
        int size = sc.nextInt();

        int[] numbers = new int[size];
        System.out.println("Enter Values of Array: ");
        for(int i=0; i < size; i++){
            numbers[i] = sc.nextInt();
        }

        System.out.println("Before Modify: ");
        for(int i:numbers){
            System.out.println(i);
        }

        numbers[0] = 100;

        System.out.println("After Modify: ");
        for(int i:numbers){
            System.out.println(i);
        }

        int sum = 0;
        for(int i:numbers){
            sum+=i;
        }
        int avg = sum/size;

        System.out.println("Sum of these numbers: "+sum);
        System.out.println("Average of these numbers: "+avg);

    }
}