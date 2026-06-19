public class try_exception{
    public static void main(String[] args){
        try{
            int a = 10/0;
            System.out.println(a);
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println("Program Finished");
    }
}