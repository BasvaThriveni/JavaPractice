import java.util.Scanner;
public class Q14_SearchEmployeeID {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no.of employees:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter employee ids:");
        int i=0;
        do{
            arr[i]=sc.nextInt();
            i++;
        }while(i<n);
        System.out.println("Enter search Id:");
        int searchId=sc.nextInt();
        int k=0;
        boolean found=false;
        do{
            if(arr[k]==searchId){
                found=true;
                break;
            }
            k++;
        }while(k<n);
        if(found){
            System.out.println("Employee found");
        }
        else{
            System.out.println("employee not found");
        }
    }
}
