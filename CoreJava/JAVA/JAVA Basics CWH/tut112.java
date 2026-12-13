

import java.io.FileWriter;
import java.io.IOException;

public class tut112 {
    //Exercise To be Solved
    public static void main(String[] args) {
        int a = 1;
        String table = " ";

        while(a<10){
            for(int i=1;i<=10;i++){
                table += a +" X "+ i + " = " +(a*i);
                table += "\n";
            }
            a++;
            table += "\n";
            table += "\n";
        }
        try{
            FileWriter obj1 = new FileWriter("Multiplication table");
            obj1.write(table);
            obj1.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
