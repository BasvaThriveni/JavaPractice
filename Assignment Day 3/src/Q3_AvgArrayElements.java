import java.util.Scanner;
public class Q3_AvgArrayElements {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of array elements:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int total=0;
        for(int i=0;i<n;i++){
            total+=arr[i];
        }
        System.out.println("Total sum:"+total);
        double average=(double) total/n;
        System.out.println("Average of array elements:"+average);
    }
}
