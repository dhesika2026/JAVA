abstract class Bank{
    abstract void calculate_interest(); //abstract method
    void show(){
        System.out.println("This is main class");
    }   //concrate method
}

class SBI extends Bank{
    int interest = 6;
    @Override
    void calculate_interest(){
        System.out.println("SBI Interest Rate is: "+interest);
    }
}

class CUB extends Bank{
    int rate = 7;
    @Override
    void calculate_interest(){
        System.out.println("CUB Interest Rate is: "+rate);
    }
}


public class abstraction{
    public static void main(String[] args){
        SBI acc1 = new SBI();
        acc1.calculate_interest();
        acc1.show();

        CUB acc2 = new CUB();
        acc2.calculate_interest();
    }
}