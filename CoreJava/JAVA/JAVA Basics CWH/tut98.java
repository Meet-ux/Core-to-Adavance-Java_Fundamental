import java.util.Calendar;
import java.util.TimeZone;

public class tut98 {
    public static void main(String[] args) {
        Calendar obj1 = Calendar.getInstance();
        System.out.println(obj1.getCalendarType());
        System.out.println(obj1.getTimeZone());

        System.out.println();

        Calendar obj2 = Calendar.getInstance(TimeZone.getTimeZone("America/Los_Angeles"));
        System.out.println(obj2.getCalendarType());
        System.out.println(obj2.getTimeZone().getID());
    }
}
