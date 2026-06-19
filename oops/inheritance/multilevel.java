class grandfather{
    void assets(){
        System.out.println("Grandfather Properties are access to his son");
    }
}

class parent extends grandfather{
    void property(){
        System.out.println("Parents Propeties are access to his son");
    }
} 

class son extends parent{
    void access(){
        System.out.println("We can access both Father and Grandfather Properties");
    }
}

public class multilevel{
    public static void main(String[] args){
        son s1 = new son();
        s1.access();
        s1.property();
        s1.assets();

        parent p1 = new parent();
        p1.assets();
        p1.property();
    }
}