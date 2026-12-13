import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class tut99 {
    public static void main(String[] args) {
        Calendar  cal1 = Calendar.getInstance();
        System.out.println(cal1.get(Calendar.YEAR));
        System.out.println(cal1.get(Calendar.MONTH));
        System.out.println(cal1.get(Calendar.DAY_OF_MONTH));
        System.out.println(cal1.get(Calendar.HOUR_OF_DAY));
        System.out.println(cal1.get(Calendar.MINUTE));
        System.out.println(cal1.get(Calendar.SECOND));

        System.out.println();
        System.out.println();

        GregorianCalendar cal2 = new GregorianCalendar();
        System.out.println(cal2.get(Calendar.YEAR));
        System.out.println(cal2.get(Calendar.MONTH));
        System.out.println(cal2.get(Calendar.DAY_OF_MONTH));
        System.out.println();

        System.out.println(cal2.isLeapYear(2020));
        System.out.println(TimeZone.getAvailableIDs()[0]);
        System.out.println(TimeZone.getAvailableIDs()[1]);
        System.out.println(TimeZone.getAvailableIDs()[2]);

    }
}
