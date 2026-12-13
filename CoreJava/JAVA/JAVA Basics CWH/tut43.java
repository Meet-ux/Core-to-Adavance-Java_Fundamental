/*
Create a class game, Which allow user to play "Guess the number" game once
1. Constructor TO GENERATE RANDOM NUMBER
2. FUNCTION TO TAKE USER INPUT
3. Function to check is it correct number entered by user is true or not
4. Getter and Setter of number of guesses
5. Use properties like number of guesses
*/

import java.util.Random;
import java.util.Scanner;

class game{
    int rand;
    int userinput;
    game(){
        rand = new Random().nextInt(100)+1;

    }
    void userinput(){
                System.out.println("Guess the number");
                Scanner input = new Scanner(System.in);
                userinput = input.nextInt();
    }
    void iscorrect(){
        while(true){
            if(rand==userinput){
                System.out.println("Correct");
                break;
            }
            else if(userinput>rand){
                System.out.print("The number is less than "+userinput);
                System.out.println(" // Enter number Again");
                Scanner input = new Scanner(System.in);
                userinput = input.nextInt();
                continue;

            }
            else if(userinput<rand){
                System.out.print("The number is greater than "+userinput);
                System.out.println(" // Enter number Again");
                Scanner input = new Scanner(System.in);
                userinput = input.nextInt();
                continue;
            }

        }

    }
}
public class tut43 {

    public static void main(String[] args) {
        game game1 = new game();
        game1.userinput();
        game1.iscorrect();

    }
}
