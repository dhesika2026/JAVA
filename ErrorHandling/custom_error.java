class InsufficientBalanceException extends Exception{
    InsufficientBalanceException (String msg){
        super(msg);
    }
}

public class custom_error{
    static void withdraw(int balance, int amount) throws InsufficientBalanceException{
        if(amount > balance){
            throw new InsufficientBalanceException("Invalid Balance");
        }
        else{
            System.out.println("Withdraw Success");
        }
    }
    public static void main(String[] args){
        try{
            withdraw(4000,5000);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}