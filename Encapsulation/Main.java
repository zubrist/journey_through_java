package Encapsulation;


class Employee{
    // private members
    private  String name;
    
    
    private  double salary;
    

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }


    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }



}

public class Main {

   public static void main(String[] args) {
    
    Employee emp = new Employee();

    emp.setName("Reja");
    System.out.println(emp.getName());

    emp.setSalary(45000);
    System.out.println(emp.getSalary());


   }
    
}
