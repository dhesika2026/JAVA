public class student{
    String name;
    String courseName;
    int duration;

    student(){
        System.out.println("Object has been created");
    }

    student(String name, String courseName, int duration){
        this.name = name;
        this.courseName = courseName;
        this.duration = duration;
        System.out.println("Parameter Constructor");
    }

    void display(){
        System.out.println("Student Name: "+name);
        System.out.println("Course Name: "+courseName);
        System.out.println("Course Duration: "+duration);
    }

    public static void main(String[] args){
        student s1 = new student("Riya", "JSD", 2);
        student s2 = new student("Rishi", "AI", 3);
        student s = new student();
        
        s1.display();
        s2.display();
    }
}