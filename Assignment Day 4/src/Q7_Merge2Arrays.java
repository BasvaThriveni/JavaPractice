import java.util.Scanner;
public class Q7_Merge2Arrays {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of array elements in array 1:");
        int n1=sc.nextInt();
        System.out.println("Enter no.of array elements in array 2:");
        int n2=sc.nextInt();
        int[] arr1=new int[n1];
        int[] arr2=new int[n2];
        int[] merged=new int[n1+n2];
        System.out.println("Enter array 1 elements:");
        for(int i=0;i<n1;i++){
            arr1[i]=sc.nextInt();
        }
        System.out.println("Enter array 2 elements:");
        for(int i=0;i<n2;i++){
            arr2[i]=sc.nextInt();
        }
        System.out.println("Array 1 before merging:");
        for(int i=0;i<n1;i++){
            System.out.print(arr1[i]+" ");
        }
        System.out.println();
        System.out.println("Array 2 before merging:");
        for(int i=0;i<n2;i++){
            System.out.print(arr2[i]+" ");
        }
        for(int i=0;i<n1;i++){
            merged[i]=arr1[i];
        }
        for(int i=0;i<n2;i++){
            merged[n1+i]=arr2[i];
        }
        System.out.println();
        System.out.println("After merging:");
        for(int i=0;i<(n1+n2);i++){
            System.out.print(merged[i]+" ");
        }
    }
}
