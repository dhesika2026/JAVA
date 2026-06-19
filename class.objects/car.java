public class car{
    String color;
    String brand;
    int year;
    
    car(String brand, String color, int year){
        this.brand = brand;
        this.color = color;
        this.year = year;
    }

    void display(){
        System.out.println("Brand Name: "+brand);
        System.out.println("Color: "+color);
        System.out.println("Year: "+year);
    }

    public static void main(String[] args){
        car c1 = new car("Lamborghini", "Red", 2025);

        c1.display();
    }
}