/*
1.Have to implement a library using java class library
2.Methods :issueBook returnBook ShowAvailableBooks
3.Properties :Array to store the available books
4.Array to store the issued books
*/



class Library1{

    String[] books;
    int no_of_books;
    String[] issued_books;

    public Library1(){
        this.books = new String[100];
        this.issued_books = new String[100];
        no_of_books = 0;
    }


    void addBook(String book){
        this.books[no_of_books]=book;
        no_of_books++;
        System.out.println( "Book name "+book+" added");
    }

    void issuebook(String i_book){
        for(int j=0;j<this.books.length;j++){
            if(this.books[j] != null && this.books[j].equals(i_book)){
                System.out.println( "Book name "+i_book+" issued");
                this.books[j]=null;
                this.issued_books[j]=i_book;
            }
        }

    }
    void returnBook(String r_book){
        for (int i = 0 ; i<this.books.length ; i++){
            if(this.books[i]==null&&this.issued_books[i].equals(r_book)){
                System.out.println( "Book name "+r_book+" returned");
                this.books[i]=r_book;
                this.issued_books[i]=null;
                break;
            }
        }
    }



    void availableBooks (){
        System.out.println("Available Books");
        for(int i=0;i<no_of_books;i++){
            if(books[i]!=null){
                System.out.print(books[i]+" ");
            }

        }
        System.out.println();
    }
    void ShowissuedBooks (){
        System.out.println("Issued Books");
        for(int i=0;i<issued_books.length;i++){
            if(issued_books[i]!=null){
                System.out.print(issued_books[i]+" ");
            }

        }
        System.out.println();
    }
}


public class tut61 {
    public static void main(String[] args) {

            Library1 centrallibrary=new Library1();
            centrallibrary.addBook("Java");
            centrallibrary.addBook("C++");
            centrallibrary.addBook("Python");
            System.out.println();

            centrallibrary.availableBooks();
            System.out.println();

            centrallibrary.issuebook("Java");
            centrallibrary.issuebook("C++");
            centrallibrary.ShowissuedBooks();
            System.out.println();

            centrallibrary.availableBooks();
            centrallibrary.returnBook("Java");
            centrallibrary.returnBook("C++");
            centrallibrary.availableBooks();


    }
}
