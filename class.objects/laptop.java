public class laptop{
    String name;
    int storage;
    String color;
    double prize;

    laptop(String name, int storage, String color, double prize){
        this.name = name;
        this.storage = storage;
        this.color = color;
        this.prize = prize;
    }

    void display(){
        System.out.println("Name: "+name);
        System.out.println("Storage: "+storage);
        System.out.println("Color: "+color);    
        System.out.println("Prize: "+prize);
    }

    public static void main(String[] args){
        laptop lp = new laptop("Lenova", 128, "White", 40000);

        lp.display();
    }
}