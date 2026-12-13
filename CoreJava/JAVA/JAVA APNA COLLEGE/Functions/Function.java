import java.util.Scanner;

public class Function {
    public static void MyName(String name) {
        System.out.print(name);
        return;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String Username = input.next();
        input.close();
        System.out.println(Username);
    }
}
