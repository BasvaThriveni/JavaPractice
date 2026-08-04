import java.util.*;
public class OnlineShoppingBillMiniProject {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter customer name:");
        String customer=sc.nextLine();
        customer=customer.trim().toUpperCase();
        System.out.println("Enter product name:");
        String product=sc.nextLine();
        product=product.replace("_"," ");
        System.out.println("Enter quantity bought:");
        int quantity=sc.nextInt();
        System.out.println("Enter price of each:");
        int price=sc.nextInt();
        int total_price=(quantity*price);
        StringBuilder bill=new StringBuilder();
        bill.append("\n===========Bill Generated==========\n");
        bill.append("customer:").append(customer).append("\n");
        bill.append("product name:").append(product).append("\n");
        bill.append("Quantity bought:").append(quantity).append("\n");
        bill.append("Price of each:").append(price).append("\n");
        bill.append("Total bill:").append(total_price).append("\n");
        System.out.println(bill);
    }
}
