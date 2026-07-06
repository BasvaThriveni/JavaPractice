import java.util.Scanner;
public class Q5_MovieTicket {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter age:");
        int age=sc.nextInt();
        if(age>=18){
            System.out.println("booking allowed");
        }
        else{
            System.out.println("booking not allowed");
        }
    }
}
