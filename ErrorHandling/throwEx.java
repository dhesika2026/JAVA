public class throwEx{
    static void agecheck(int age){
            if(age<0){
                throw new ArithmeticException("Age must not be negative");
            }
            else{
                System.out.println("Valid Age");
            }
    }

    public static void main(String[] args){
        try{
            agecheck(20);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}