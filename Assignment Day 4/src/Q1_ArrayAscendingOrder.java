import java.util.Scanner;
public class Q1_ArrayAscendingOrder {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of elements:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Array before arranging in ascending order:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        int temp=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]>arr[j]){
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println();
        System.out.println("Array after arranging in ascending order:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
