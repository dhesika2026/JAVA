interface calling{
    void make_call();
}
interface photo{
    void make_photo();
}

class buttonmobile implements calling{
   public void make_call(){
    System.out.println("Make the call");
   }
}
class touchpad implements calling,photo{
    public void make_call(){
    System.out.println("Make the call");
   }
   public void make_photo(){
    System.out.println("Take the photo");
   }
}
public class InhertEx{
    public static void main(String[] args){
        buttonmobile btn=new buttonmobile();
         btn.make_call();

        touchpad t1=new touchpad();
        t1.make_call();
        t1.make_photo();
    }

}