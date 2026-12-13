import java.util.Scanner;

/*
1.Have to implement a library using java class library
2.Methods :issueBook returnBook ShowAvailableBooks
3.Properties :Array to store the available books
4.Array to store the issues books
*/

class library{
    String[] issued ={"Null","Null","Null","Null","Null" , "Null"} ;
    String[] available = {"M2","M3","CNS","DBMS","OS","SPM"};

    public void issueBook(){
        System.out.println();

        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();

        if(choice==0){
            System.out.println(available[0]);
            issued[0] = "M2";
            available[0] = "Null";
        }
        else if(choice==1){
            System.out.println(available[1]);
            issued[1] = "M3";
            available[1] = "Null";
        }
        else if(choice==2){
            System.out.println(available[2]);
            issued[2] = "CNS";
            available[2] = "Null";
        }
        else if(choice==3){
            System.out.println(available[3]);
            issued[3] = "DBMS";
            available[3] = "Null";
        }
        else if(choice==4){
            System.out.println(available[4]);
            issued[4] = "OS";
            available[4] = "Null";
        }
        else if(choice==5){
            System.out.println(available[5]);
            issued[5] = "SPM";
            available[5] = "Null";
        }
        System.out.println("Book_issued");
    }
    public void returnBook(){
        System.out.println("Enter Book Number to return : 0 1 2 3 4 5 ");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();

        if(choice==0){
            System.out.println(issued[0]);
            available[0] = "M2";
        }

        else if(choice==1){
            System.out.println(issued[1]);
            available[1] = "M3";
        }

        else if(choice==2){
            System.out.println(issued[2]);
            available[2] = "CNS";
        }

        else if(choice==3){
            System.out.println(issued[3]);
            available[3] = "DBMS";
        }

        else if(choice==4){
            System.out.println(issued[4]);
            available[4] = "OS";
        }

        else if(choice==5){
            System.out.println(issued[5]);
            available[5] = "SPM";
        }

        System.out.println("Book_returned");
    }

    public void ShowAvailableBooks(){
        System.out.println();
         System.out.println("Book_available Enter Index to continue");
         int count = 0;
        for(String i : available){
            System.out.print(count+" for "+i +";  ");
            count++;
        }
    }


    public void ShowIssuedBooks(){
        System.out.println("Total_Books_Issued");
        for(String i : issued){
            System.out.print(i+" ");
        }
    }

}
public class tut51 {
    public static void main(String[] args) {
        library obj =  new library();
        int n = 6;
        while(n-->0){
            obj.ShowAvailableBooks();
            obj.issueBook();
            continue;
        }
        obj.ShowIssuedBooks();
        obj.ShowAvailableBooks();
        int m = 6;
        while(m-->0){
            obj.ShowAvailableBooks();
            obj.returnBook();
        }
        obj.ShowAvailableBooks();

    }
}
