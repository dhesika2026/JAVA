public class rectangle{
    int l;
    int b;
    
    rectangle(int l, int b){
        this.l = l;
        this.b = b;
    }

    int area(){
        return l*b;
    }

    public static void main(String[] args){
        rectangle rect = new rectangle(23, 67);

        int area = rect.area();
        System.out.println("Area of Rectangle: "+area);
    }
}