import java.util.Date;

public class tut97 {
    public static void main(String[] args) {
        Date date = new Date();
        System.out.println(date);
        System.out.println(date.getTime());//No of miliseconds passed
        System.out.println("Date is " +date.getDate());
        System.out.println("Seconds is " +date.getSeconds());
        System.out.println("Minutes is " +date.getMinutes());
        System.out.println("Hours is " +date.getHours());
        System.out.println("Day is " +date.getDay());
        System.out.println("Month is " +date.getMonth());
        System.out.println("Year Passed Since 1900 is " +date.getYear());
    }
}
