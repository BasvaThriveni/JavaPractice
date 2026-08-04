import java.util.*;
class Restaurant{
    Scanner sc=new Scanner(System.in);
    String itemName;
    int quantity;
    float price;
    Restaurant(){
        System.out.println("Item ordered:");
        this.itemName=sc.nextLine();
        System.out.println("Quantity bought:");
        this.quantity=sc.nextInt();
        System.out.println("Price per each:");
        this.price=sc.nextFloat();
    }
    void generateBill(){
        System.out.println("=====TOTAL BILL=====");
        System.out.println("Item:"+itemName);
        System.out.println("Quantity:"+quantity);
        System.out.println("Price per each:"+price);
        System.out.println("Total Bill:"+(quantity*price));
    }
}
public class Q17RestaurantBillingSystem {
    public static void main(String[] args) {
        Restaurant res=new Restaurant();
        res.generateBill();
    }
}
