import java.util.Scanner;
public class Q19_ShoppingMallBilling {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of products");
        int n=sc.nextInt();
        int[] products=new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter the price of product "+(i+1)+":");
            products[i]=sc.nextInt();
        }
        int total_bill=0;
        int highest=products[0];
        int lowest=products[0];
        for(int i=0;i<n;i++){
            total_bill+=products[i];
        }
        for(int i=0;i<n;i++){
            if(products[i]<lowest){
                lowest=products[i];
            }
            if(products[i]>highest){
                highest=products[i];
            }
        }
        double average=(double) total_bill/n;
        System.out.println("Total no.of products:"+n);
        System.out.println("Total bill:"+total_bill);
        System.out.println("Average:"+average);
        System.out.println("Highest price:"+highest);
        System.out.println("Lowest price:"+lowest);
    }

}
