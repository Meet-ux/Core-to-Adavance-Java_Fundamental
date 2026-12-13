import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class tut102 {
    //Exercise To Be solved
    public static void main(String[] args) {
        LocalDateTime today = LocalDateTime.now();

//        System.out.println("Today is " + today);
        //q4
        DateTimeFormatter df2 = DateTimeFormatter.ofPattern("dd/MM/yyyy -- HH:mm:ss ");
        String myDate = today.format(df2);
        System.out.println(myDate);
    }
}
