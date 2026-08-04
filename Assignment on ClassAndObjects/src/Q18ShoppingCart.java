import java.util.*;
class ShoppingCart{
    Scanner sc=new Scanner(System.in);
    String productName;
    int quantity;
    float cost;

    ShoppingCart(){
        System.out.println("Enter product bought:");
        this.productName=sc.nextLine();
        System.out.println("Enter quantity");
        this.quantity=sc.nextInt();
        System.out.println("Enter cost per each product:");
        this.cost=sc.nextFloat();
    }
    float calculateTotal(){
        System.out.println("Product Name : "+productName);
        System.out.println("Quantity : "+quantity);
        System.out.println("Price of each : "+cost);
        float totalBill=(float)quantity*cost;
        return totalBill;
    }
}
public class Q18ShoppingCart {
    public static void main(String[] args) {
        ShoppingCart cart=new ShoppingCart();
        float totalBill=cart.calculateTotal();
        System.out.println("Total Bill = "+totalBill);
    }
}
