class A{
    void show(){
        System.out.println("Method A");
    }
}

interface B{
    public void Bmethod();
}

interface C{
    public void Cmethod();
}

class D extends A implements B,C{
    void Dmethod(){
        System.out.println("Method D");
    }
    public void Bmethod(){
        System.out.println("Method B");
    }
    public void Cmethod(){
        System.out.println("Method C");
    }
}

public class hybrid_inheritance{
    public static void main(String[] args){
        D obj = new D();
        obj.Dmethod();
        obj.Bmethod();
        obj.Cmethod();
    }
}