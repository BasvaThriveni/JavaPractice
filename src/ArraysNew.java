import java.util.Scanner;
public class ArraysNew {
    public static void main(String[] args){
        //static
        int arr[]=new int[5];
        arr[0]=10;
        arr[1]=20;
        arr[2]=30;
        arr[3]=40;
        arr[4]=50;
        System.out.println(arr[0]);//10
        //System.out.println(arr[20]);//index out of bound exception
        Scanner sc=new Scanner(System.in);
        System.out.print("enter array length, n:");
        int n=sc.nextInt();
        int ar[] = new int[n];
        System.out.print("enter array elements:");
        for(int i=0;i<ar.length;i++){
            ar[i]=sc.nextInt();
        }
        for(int j=0;j<ar.length;j++){
            System.out.print(ar[j]+" ");
        }
        //find an element
        System.out.print("\ngive search element:");
        int k=sc.nextInt();
        boolean a=false;
        for(int j=0;j<ar.length;j++){
            if(k==ar[j]){
                a=true;
                break;
            }
        }
        if(a==true){
            System.out.println("Element found");
        }
        else{
            System.out.println("element not found");
        }
        //smallest element
        int smallest=ar[0];
        for(int i=0;i<ar.length;i++){
            if(ar[i]<smallest){
                smallest=ar[i];
            }
        }
        System.out.print("smallest element:"+smallest);
    }
}
