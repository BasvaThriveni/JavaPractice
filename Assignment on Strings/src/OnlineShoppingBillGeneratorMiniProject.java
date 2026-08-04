import java.util.*;
public class OnlineShoppingBillGeneratorMiniProject {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of products:");
        int n=sc.nextInt();
        String[] products=new String[n];
        int[] quantity=new int[n];
        int[] eachPrice=new int[n];
        sc.nextLine();
        System.out.println("Enter product names:");
        for(int i=0;i<n;i++){
            products[i]=sc.nextLine();
        }
        for(int i=0;i<n;i++){
            System.out.println("Enter quantity of "+products[i]+" bought:");
            quantity[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.println("Enter the price of each "+products[i]+ ":");
            eachPrice[i]=sc.nextInt();
        }
        System.out.println("Product\t\t\t\tPrice of each\t\t\t\tQuantity\t\t\tTotal");
        for(int i=0;i<n;i++){

            System.out.println(products[i]+"\t\t\t\t"+eachPrice[i]+"\t\t\t\t\t\t\t\t"+quantity[i]+"\t\t\t\t"+(eachPrice[i]*quantity[i]));
        }
        int total=0;
        for(int i=0;i<n;i++){
            total+=(eachPrice[i]*quantity[i]);
        }
        System.out.println("Total bill:"+total);
    }
}
