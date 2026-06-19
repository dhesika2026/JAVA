public class BankAccount{
    String accountholdername;
    int accountno;
    double balance;
    BankAccount(String accountholdername,int accountno,double balance){
        this.accountholdername=accountholdername;
        this.accountno=accountno;
        this.balance=balance;
    }
    void deposite(double amount){
        balance=amount+balance;
        System.out.println("Your amount deposite succesfully:"+amount);
    }
    void withdraw(double amount){
        if(amount<balance){
            balance=balance-amount;
            System.out.println("withdraw succesfully:"+amount);
        }else{
            System.out.println("Insufficient balance");
        }
    }
    void displaybalance(){
        System.out.println("Account holdername:"+accountholdername);
        System.out.println("Account number:"+accountno);
        System.out.println("Current balance:"+balance);
    }
    public static void main(String[] args){
        BankAccount acc1=new BankAccount("kumar",123456,5000);
        acc1.deposit(2000);
        acc1.withdraw(9000);
        acc1.displaybalance();
    }
}