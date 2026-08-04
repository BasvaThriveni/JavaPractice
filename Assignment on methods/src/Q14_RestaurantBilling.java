import java.util.Scanner;
public class Q14_RestaurantBilling {
    Scanner sc=new Scanner(System.in);
    String[] item;
    double[] price;
    void addItem(int n){
        item=new String[n];
        price=new double[n];
        System.out.println("Enter name of the item:");
        for(int i=0;i<n;i++){
            item[i]=sc.nextLine();
        }
        for(int i=0;i<n;i++){
            System.out.println("Enter value of "+item[i]);
            price[i]=sc.nextDouble();
        }
    }
    double calculateBill(int n){
        double totalBill=0;
        for(int i=0;i<n;i++){
            System.out.println(item[i]+" cost = Rs."+price[i]);
            totalBill+=price[i];
        }
        return totalBill;
    }
    void displayBill(double totalBill){
        System.out.println("Total Bill = "+totalBill);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of products:");
        int n=sc.nextInt();
        Q14_RestaurantBilling obj=new Q14_RestaurantBilling();
        obj.addItem(n);
        double totalBalance=obj.calculateBill(n);
        obj.displayBill(totalBalance);
    }
}
