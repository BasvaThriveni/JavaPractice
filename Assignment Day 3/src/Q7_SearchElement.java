import java.util.Scanner;
public class Q7_SearchElement {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of array elements:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter search element:");
        int search=sc.nextInt();
        int i;
        boolean found=false;
        for(i=0;i<n;i++){
            if(arr[i]==search){
                System.out.println("Element found at index:"+i);
                found=true;
            }
        }
        if(!found){
            System.out.println("Element not found");
        }
    }
}
