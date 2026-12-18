package Encapsulation;



public class MainOutside {
    public static void main(String[] args) {
    
    Employee emp = new Employee();

    emp.setName("Reja");
    System.out.println(emp.getName());

    emp.setSalary(45000);
    System.out.println(emp.getSalary());


   }
}
