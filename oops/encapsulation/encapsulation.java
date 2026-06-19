class bank{
    private double balance;

    public double get_bal(){
        return balance;
    }

    public void set_bal(double balance){
        this.balance = balance;
    }
}

public class encapsulation{
    public static void main(String[] args){
        bank obj = new bank();
        obj.set_bal(2000);
        System.out.println("Balance: "+obj.get_bal());
    }
}