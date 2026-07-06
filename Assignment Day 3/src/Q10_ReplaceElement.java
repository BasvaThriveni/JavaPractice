import java.util.Scanner;
public class Q10_ReplaceElement {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of array elements:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter array elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Array before replacement:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println("Enter index of the element to replace:");
        int replace=sc.nextInt();
        System.out.println("Enter element to replace");
        int element=sc.nextInt();
        arr[replace]=element;
        System.out.println("Elements after replacing");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
