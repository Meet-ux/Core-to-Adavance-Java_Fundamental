
/*
          Create lib managent system
          1. Book should have info like:
             a.Book name
             b.Book author
             c.Issued to
             d.Issued on
          2.User Should be able to add boooks return issued books , issue books
          3.Assume that all the users are registered with their names in the central database
         */
import java.awt.print.Book;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

class Central_library{
    Scanner sc = new Scanner(System.in);
    ArrayList<String> Availaible_books = new ArrayList<String>();
    ArrayList<String> Issued_books = new ArrayList<String>();
    ArrayList<String> User = new ArrayList<>();

    public void add_User(){
            System.out.println("Enter Username to Register to library :");
            String username = sc.nextLine();
            User.add(username);
            System.out.println("User Registered With Name :-- "+username);
    }

    public void add_Book(){

        System.out.println("Enter Book Name to be added:");
        String bookName = sc.nextLine();
        System.out.println("Enter Book Author:");
        String bookAuthor = sc.nextLine();


        Availaible_books.add( bookName+ " By "+bookAuthor);
        System.out.println("Book Added Successfully");

    }


    public void issue_Book(){
        if(Availaible_books.size()==0){
            System.out.println("Book Not Available");
            return;
        }

        System.out.println("Enter Book Name to issue:");
        String bookName = sc.nextLine();
        System.out.println("Enter Book Author:");
        String bookAuthor = sc.nextLine();
        System.out.println("Enter name of user Who want to issue /Enter Registered Username Only  ");
        String username = sc.nextLine();

        if (User.contains(username)){
            String BooktoIssue = bookName+ " By "+bookAuthor;
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss a");
            for(int i = 0; i< Availaible_books.size(); i++){
                if(Availaible_books.get(i).equalsIgnoreCase(BooktoIssue)){
                    Availaible_books.remove(i);
                    Issued_books.add(BooktoIssue);
                    System.out.println("Book Issued Successfully to " + username +"AT TIME "+now.format(formatter));
                }
                else{
                    System.out.println("Book Not Available");
                }
            }
        }
        else{
            System.out.println("Cant Issue Book to Unverified User Please Register and try again");
        }


    }

    public void return_Book(){
        if(Issued_books.isEmpty()){
            System.out.println("No Book to  Return");
            return;
        }
        System.out.println("Enter Book Name to return:");
        String bookName = sc.nextLine();
        System.out.println("Enter Book Author:");
        String bookAuthor = sc.nextLine();
        String BooktoReturn = bookName+ " By "+bookAuthor;
        for(int i = 0; i< Issued_books.size(); i++){
            if(Issued_books.get(i).equalsIgnoreCase(BooktoReturn)){
                Issued_books.remove(i);
                System.out.println("Book Returned Successfully");
                Availaible_books.add(BooktoReturn);
            }
        }
    }

    public void  Show_ABooks(){
        if(Availaible_books.isEmpty()){
            System.out.println("NO BOOKS AVAILABLE");
            return;
        }
        int count = 1;
        System.out.println("Available Books:");
        for(String book : Availaible_books){
            System.out.println(count+") "+book);
            count++;
        }
    }
    public void  Show_IBooks(){
        if(Issued_books.isEmpty()){
            System.out.println("NO BOOKS ISSUED");
            return;
        }
        int count = 1;
        System.out.println("Issued Books:");
        for(String book : Issued_books){
            System.out.println(count+") "+book);
            count++;
        }
    }
    public  void  show_users(){
        if(User.isEmpty()){
            System.out.println("NO USERS AVAILABLE");
        }
        else{
            for(String users : User){
                System.out.println(users);
            }
        }
    }

}

public class tut104 {
    public static void main(String[] args) {
            Central_library obj = new Central_library();
            while (true){
                System.out.println("What you want to ? \n To Add Press 1\n To Issue Press 2\n To See Available Books Press 3 \n To see Issued Books Press 4 \n To Return Press 5 \n To See Registers Users press 6\n To  Register Users press 7  \n To Exit Press 8");
                Scanner sc = new Scanner(System.in);
                int choice = sc.nextInt();
                if(choice == 1){
                    obj.add_Book();
                }
                else if(choice == 2){
                    obj.issue_Book();
                }
                else if(choice == 3){
                    obj.Show_ABooks();
                }
                else if(choice == 4){
                    obj.Show_IBooks();
                }
                else if (choice ==  5) {
                    obj.return_Book();
                }
                else if(choice == 6){
                    obj.show_users();
                }
                else if(choice == 7){
                    obj.add_User();
                }
                else if(choice == 8){
                    break;
                }
                else{
                    System.out.println("Invalid choice");
                }
            }

    }
}
