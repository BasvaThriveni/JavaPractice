import java.util.*;
class LMS{
    Scanner sc=new Scanner(System.in);
    int[] bookId;
    String[] bookName;
    String[] author;
    int[] price;
    int[] copies;
    int count=0;

    LMS(){
        bookId=new int[10];
        bookName=new String[10];
        author=new String[10];
        price=new int[10];
        copies=new int[10];
    }
    void addBook(){
        System.out.println("Enter Book id:");
        bookId[count]=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Book name:");
        bookName[count]=sc.nextLine();
        System.out.println("Enter author name:");
        author[count]=sc.nextLine();
        System.out.println("Enter price of book:");
        price[count]=sc.nextInt();
        System.out.println("Enter no.of copies available:");
        copies[count]=sc.nextInt();
        count++;
    }
    void searchBook(){
        System.out.println("Enter Book id to search");
        int id=sc.nextInt();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(id==bookId[i]){
                found=true;
                System.out.println("Book Found");
                System.out.println("Book Id:"+bookId[i]);
                System.out.println("Book name:"+bookName[i]);
                System.out.println("Author name:"+author[i]);
                System.out.println("Price of the book:"+price[i]);
                System.out.println("No.of copies available:"+copies[i]);
            }
        }
        if(!found){
            System.out.println("Book not found");
        }
    }
    void issueBook(){
        System.out.println("Enter Book Id:");
        int id=sc.nextInt();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(id==bookId[i]){
                found=true;
                copies[i]--;
                System.out.println("Book : "+bookName[i]+" issued");
                System.out.println("No.of copies available:"+(copies[i]));
            }
        }
        if(!found){
            System.out.println("Book not found");
        }
    }
    void returnBook(){
        System.out.println("Enter book id:");
        int id=sc.nextInt();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(id==bookId[i]){
                found=true;
                copies[i]++;
                System.out.println("Book name: "+bookName[i]+" returned");
                System.out.println("Available copies:"+copies[i]);
            }
        }
        if(!found){
            System.out.println("Book Id not found");
        }
    }
    void displayBooks(){
        if(count==0){
            System.out.println("No books available");
        }
        for(int i=0;i<count;i++){
            System.out.println("\nBook Name:"+bookName[i]);
            System.out.println("Book Id:"+bookId[i]);
            System.out.println("Author:"+author[i]);
            System.out.println("Price:"+price[i]);
            System.out.println("No.of copies available:"+copies[i]);
        }
    }
}
public class MiniProjectLMS {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int option;
        LMS lms=new LMS();
        do{
            System.out.println("\nEnter option:");
            System.out.println("1.Add Book\n2.Search Book\n3.Issue Book\n4.Return Book\n5.Display Books\n6.Exit");
            option=sc.nextInt();
            switch(option){
                case 1:
                    lms.addBook();
                    break;
                case 2:
                    lms.searchBook();
                    break;
                case 3:
                    lms.issueBook();
                    break;
                case 4:
                    lms.returnBook();
                    break;
                case 5:
                    lms.displayBooks();
                    break;
                case 6:
                    System.out.println("......Exiting.....");
                    break;
                default:
                    System.out.println("Invalid option, choose again");
            }
        }while(option!=6);
    }
}
