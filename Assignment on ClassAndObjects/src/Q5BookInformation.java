import java.util.*;
class Book{
    Scanner sc=new Scanner(System.in);
    int bookId;
    String bookName;
    String authorName;
    float price;
    Book(){
        System.out.println("Enter book id:");
        this.bookId=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter book name:");
        this.bookName=sc.nextLine();
        System.out.println("Enter author's name:");
        this.authorName=sc.nextLine();
        System.out.println("Enter price:");
        this.price=sc.nextFloat();
    }
    void display(){
        System.out.println("Book id:"+bookId);
        System.out.println("Book name:"+bookName);
        System.out.println("Author name:"+authorName);
        System.out.println("Price:"+price);
    }
}
public class Q5BookInformation {
    public static void main(String[] args) {
        Book book=new Book();
        book.display();
    }
}
