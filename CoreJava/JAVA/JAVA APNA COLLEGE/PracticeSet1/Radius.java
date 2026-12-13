import java.util.*;

public class Radius {
    public static double circum(float r) {
        return r * 2 * 3.14;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        System.out.println(circum(a));
        input.close();

    }
}
