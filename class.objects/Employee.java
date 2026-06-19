public class Employee{
    String name;
    String position;
    double salary;

    void display(){
        System.out.println("Employee Name: "+name);
        System.out.println("Employee Position: "+position);
        System.out.println("Employee Salary: "+salary);
    }

    public static void main(String[] args){
        Employee emp1 = new Employee();

        emp1.name = "Riya";
        emp1.position = "Developer";
        emp1.salary = 40000;

        emp1.display();
    }
}