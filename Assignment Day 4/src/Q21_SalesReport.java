import java.util.Scanner;
public class Q21_SalesReport {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] sales=new int[12];
        System.out.println("Enter sales of each month:");
        for(int i=0;i<12;i++){
            sales[i]=sc.nextInt();
        }
        int total_sales=0;
        int highest=sales[0];
        int lowest=sales[0];
        int bestPerformingMonth=0;
        for(int i=0;i<12;i++){
            total_sales+=sales[i];
            if(sales[i]<lowest){
                lowest=sales[i];
            }
            if(sales[i]>highest){
                highest=sales[i];
                bestPerformingMonth=(i+1);
            }
        }
        double average=(double) total_sales/12;
        System.out.println("Total sales:"+total_sales);
        System.out.println("Average:"+average);
        System.out.println("Highest sales:"+highest);
        System.out.println("Lowest sales:"+lowest);
        System.out.println("Best performing Month:"+bestPerformingMonth);

    }

}
