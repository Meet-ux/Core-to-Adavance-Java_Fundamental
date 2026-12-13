import java.util.Scanner;

public class practice {
    public static void main(String[] args){
        System.out.println("Hello World");
        int a = 10;
        System.out.println("My number is "+ a);
        String name = "meet";
        System.out.println("My name is "+ name+" is");

        Scanner sc = new Scanner(System.in);
        //int birthdate = sc.nextInt();
        //System.out.println("My birthdate is "+birthdate);

        float sgpa = 4.1f;

        String criteria = (sgpa>8.0)?"Eligible":(sgpa<8.0&&sgpa>5.0)?"Ineligible":"Fail";
        System.out.println(criteria);
    }
}
