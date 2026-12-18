package Encapsulation;

class Student{
    private  int age;

    public  void SetAge(int StudentAge){
        this.age = StudentAge;
    }
    public  int GetAge(){
        return  this.age;
    }

}

public class Teacher {
    public static void main(String[] args) {
        Student st = new  Student();

        st.SetAge(26);
        System.out.println(st.GetAge());
    }
    
}