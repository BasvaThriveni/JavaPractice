import java.util.Scanner;
public class Arrays {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int ar[]={100,200,800};
        int[] arr=new int[8];
        for(int i=0;i<ar.length;i++){
            System.out.println(ar[i]);
        }
        for(int i=0;i<arr.length;i++){
            System.out.println("enter array element");
            arr[i]=sc.nextInt();
        }
        System.out.println("array elements are:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
        System.out.println("\n2enter length of the array, n:");
        int n=sc.nextInt();
        int array[]=new int[n];
        System.out.println("enter array elements");
        for(int i=0;i<n;i++){
            array[i]=sc.nextInt();
        }
        System.out.println("enter deadline for charge");
        int k=sc.nextInt();
        int count=0;
        for(int i=0;i<n;i++){
            if(array[i]>=k){
                count++;
            }
        }
        System.out.println("no.of chargers above deadline:"+count);
    }
}
