interface print{
    // public void printable();
    void printable();
}
interface scan{
    // public void scanable();
    void scanable();
}
 
class printer implements print, scan{
    String print = "Hi"; 
    void print(){
        System.out.println("This makes printing "+print);
    }
    public void printable(){
        System.out.println("This makes copy");
    }
    public void scanable(){
        System.out.println("This gets value");
    }
}

public class multiple_inheritance{
    public static void main(String[] args){
        print p1 = new printer();
        p1.printable();
        // p1.scanable();

        scan s1 = new printer();
        s1.scanable();
    }
}