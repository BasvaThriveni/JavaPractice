import java.util.Scanner;
public class Q9_CopyArray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of array elements:");
        int n=sc.nextInt();
        int[] arr1=new int[n];
        System.out.println("Enter array 1 elements");
        for(int i=0;i<n;i++){
            arr1[i]=sc.nextInt();
        }
        System.out.println("Elements of array 1:");
        for(int i=0;i<n;i++){
            System.out.print(arr1[i]+" ");
        }
        int[] arr2=new int[n];
        System.out.println();
        System.out.println("copying array 1 elements to array 2");
        for(int i=0;i<n;i++){
            arr2[i]=arr1[i];
        }
        System.out.println("Elements of array 2:");
        for(int i=0;i<n;i++){
            System.out.print(arr2[i]+" ");
        }
    }
}
