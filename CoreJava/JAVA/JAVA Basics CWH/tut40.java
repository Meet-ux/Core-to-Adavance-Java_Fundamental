//Accesses modifiers and getters and setters
import java.util.*;
class  student{
    private int id ;
    private String name;
    private int salary;

    public void setdetails(String name , int id , int salary ){
        this.id = id;
        this.salary = salary;
        this.name   = name;
    };
    public void getdetails(){
        System.out.println("Name : "+name);
        System.out.println("ID : "+id);
        System.out.println("Salary : "+salary);
    }
}
public class tut40 {
    public static void main(String[] args) {

        //Creating object for the class student
        student meet = new student();
        student harry = new student();


        //Setting details of student
        meet.setdetails("Meet Prajapat",101,200000000);
        harry.setdetails("Harry Potter",102,300000000);

        //Getting details of student
        meet.getdetails();
        System.out.println();
        harry.getdetails();
    }
};
