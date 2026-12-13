import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class tut101 {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println("Today is " + today);

        DateTimeFormatter df2 = DateTimeFormatter.ofPattern("dd/MM/yyyy -- E");
        String myDate = today.format(df2);
        System.out.println(myDate);
        //System.out.println("Today according to formatter is " + format.format(today));

        DateTimeFormatter df3 = DateTimeFormatter.ISO_LOCAL_DATE;
        System.out.println(df3.format(today));

    }
}
