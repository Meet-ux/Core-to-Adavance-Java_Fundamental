
public class PowerFunction {
    public static int power(int x , int n) {
        int PowerVal =  1;
        for(int i=1;i<=n;i++){
            PowerVal = PowerVal*x;
        }
        return PowerVal;
    }
    public static void main(String[] args) {
        System.out.println(power(11, 3));
    }
}