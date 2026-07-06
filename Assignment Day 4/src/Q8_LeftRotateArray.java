import java.util.Scanner;
public class Q8_LeftRotateArray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of array elements:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Before rotating:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        int temp=arr[0];
        for(int i=0;i<n-1;i++){
           arr[i]=arr[i+1];
        }
        arr[n-1]=temp;
        System.out.println();
        System.out.println("After rotating:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
