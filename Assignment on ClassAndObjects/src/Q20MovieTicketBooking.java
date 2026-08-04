import java.util.*;
class MovieTicket{
    Scanner sc=new Scanner(System.in);
    String movieName;
    float price;
    int n;
    MovieTicket(){
        System.out.println("Enter movie name:");
        movieName=sc.nextLine();
        System.out.println("Enter the price of each ticket:");
        price=sc.nextFloat();
        System.out.println("Enter no.of tickets needed:");
        n=sc.nextInt();
    }
    float calculateAmount(){
        float totalAmount=(float)price*n;
        return totalAmount;
    }
    void display(float total){
        System.out.println("Movie name:"+movieName);
        System.out.println("Price of each ticket:"+price);
        System.out.println("No.of tickets:"+n);
        System.out.println("Total Amount:"+"₹"+total);
    }
}
public class Q20MovieTicketBooking {
    public static void main(String[] args) {
        MovieTicket movie=new MovieTicket();
        float totalBill=movie.calculateAmount();
        movie.display(totalBill);
    }
}
