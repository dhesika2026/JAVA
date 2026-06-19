import java.util.*;
public class TwoD{
    public static void main(String[] args){
        int[][] numbers=new int[3][4];
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter numbers:");
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
                System.out.print("Element of["+i+"]["+j+"]:");
                numbers[i][j]=scanner.nextInt();
            }
        }
        System.out.println("Output of an array:");
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
                System.out.print(numbers[i][j]+"");
            }
            System.out.println();
        }
        int firstele=numbers[2][3];
        System.out.println(firstele);
    }
}