class vehicle{
    void display(){
        System.out.println("Vehicle is Parent Class");
    }
}
class two_wheeler extends vehicle{
    void fuel_type(){
        System.out.println("Petrol is Fuel Type for Two Wheeler");
    }
}

public class single_inheritance{
    public static void main(String[] args){
        two_wheeler tw1 = new two_wheeler();
        tw1.fuel_type();
        tw1.display();
    }
}