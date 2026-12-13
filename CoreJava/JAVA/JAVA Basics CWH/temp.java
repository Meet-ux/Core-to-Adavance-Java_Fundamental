import java.util.Scanner;

class Library {
    String[] available = {"M2","M3","CNS","DBMS","OS","SPM"};
    String[] issued = new String[6];

    Scanner input = new Scanner(System.in);

    public void showAvailableBooks() {
        System.out.println("\nAvailable Books:");
        for (int i = 0; i < available.length; i++) {
            if (available[i] != null) {
                System.out.println(i + " -> " + available[i]);
            }
        }
    }

    public void showIssuedBooks() {
        System.out.println("\nIssued Books:");
        for (int i = 0; i < issued.length; i++) {
            if (issued[i] != null) {
                System.out.println(i + " -> " + issued[i]);
            }
        }
    }

    public void issueBook() {
        System.out.print("\nEnter book index to issue: ");
        int choice = input.nextInt();

        if (choice >= 0 && choice < available.length && available[choice] != null) {
            issued[choice] = available[choice];
            available[choice] = null;
            System.out.println("Book Issued Successfully!");
        } else {
            System.out.println("Invalid choice or Book already issued!");
        }
    }

    public void returnBook() {
        System.out.print("\nEnter book index to return: ");
        int choice = input.nextInt();

        if (choice >= 0 && choice < issued.length && issued[choice] != null) {
            available[choice] = issued[choice];
            issued[choice] = null;
            System.out.println("Book Returned Successfully!");
        } else {
            System.out.println("Invalid choice or No book issued at this index!");
        }
    }
}

public class temp{
    public static void main(String[] args) {
        Library lib = new Library();

        // Example flow
        lib.showAvailableBooks();
        lib.issueBook();
        lib.showIssuedBooks();
        lib.showAvailableBooks();

        lib.returnBook();
        lib.showAvailableBooks();
    }
}
