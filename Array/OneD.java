public class OneD{
    public static void main(String[] args){
        String[] colors={"red","green","blue"};
        System.out.println("Befor modify:");
        for(int a=0;a<colors.length;a++){
        System.out.println(colors[a]);
        }
    
    colors[1]="yellow";
    System.out.println("After modify:");
        for(int a=0;a<colors.length;a++){
         System.out.println(colors[a]);
        }
}
}