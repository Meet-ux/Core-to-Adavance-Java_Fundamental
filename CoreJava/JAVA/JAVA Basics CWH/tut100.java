import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class tut100 {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println("Today is " + today);

        LocalDate yesterday = today.minusDays(1);
        System.out.println("Yesterday is " + yesterday);

        LocalTime now = LocalTime.now();
        System.out.println("Now is " + now);

        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println("DateTime is " + dateTime);
    }

}
