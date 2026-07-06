import java.util.Scanner;
public class Q6_FreeDelivery {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter ordered amount:");
        float amount=sc.nextFloat();
        if(amount>499){
            System.out.println("Free delivery available");
        }
        else{
            System.out.println("Delivery charges applicable");
        }
    }
}
