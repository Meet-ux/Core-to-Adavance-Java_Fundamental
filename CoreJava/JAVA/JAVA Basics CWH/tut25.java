import javax.xml.stream.events.Characters;

public class tut25 {
    static int question1(int m , int n ) {
        for (int j = m; j > 0; j--) {
            for (int k = 0; k < j; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        return 0 ;
    }
    static int question2(int a) {
        int count = 0;
        while (a > 0) {
            if (a % 2 == 0) {
                count += a;
            }
            a--; // Always decrease to avoid infinite loop
        }
        return count;
    }

    //QUESTION 3 DONE PREVIOUS TUT
    static int question4(int a) {
            int count = 10;
            while (count >0) {
                System.out.println(a+" x "+count+" = "+a*count);
                count--;
            }
            return a;
    }

    static int question5(int a) {
        int n = a;
        int count = 1;
        for(int i = 1 ; i<=n ; i++){
            count = count*a;
            a--;
        }
        return count;
    }

    static int question6(int a) {
        int count = 1;
        while (a >= 1) {
            count = count*a;
            a--;
        }
        return count;
    }

    static int question7(int n) {
         // Number of rows
        int i = n; // Start from n

        while (i > 0) {
            int j = 0;
            while (j < i) {
                System.out.print("*");
                j++;
            }
            System.out.println();
            i--;
        }
        return n;
    }

    static int question8(int a ) {
        int count = 1;
        int sum = 0;
        while (count >=1 && count <=10) {
            System.out.println(a+" x "+count+" = "+a*count);
            sum =  sum + a*count;
            count++;
        }
        System.out.println("sum of all numbers in table is = "+sum);
        return a;
    }

    static int question11(int a) {
        int count = 0;
        int n = a;
        for (int i = 1; i <=n; i++) {
            if (a % 2 == 0) {
                count = count + a;
            }
            a--;
        }
        return count;
    }
    public static void main(String[] args) {
    System.out.println(question11(10));
    }
}

