import java.util.*;

class Employee{
        int id;
        String name;
        String salary;
        void printDetails(){
            System.out.println("Name: "+name);
            System.out.println("ID: "+id);
        }
        void getsalary(){
            System.out.println("Salary: "+salary);
        }
}


public class tut38 {
    public static void main(String[] args) {
        //Creating object
        Employee Meet = new Employee();
        Employee Harry = new Employee();

        //Setting paramateres for object MEET
        Meet.id = 101;
        Meet.name = "MEET_PRAJAPAT";
        Meet.salary = "30lpa";

        //Setting paramateres for object Harry
        Harry.id = 102;
        Harry.name = "Haris Khan";
        Harry.salary = "50lpa";

        //Calling methood for objects
        Meet.printDetails();
        Meet.getsalary();
        System.out.println();
        Harry.printDetails();
        Harry.getsalary();


    }
}
