import java.util.Scanner;
public class Q5_FrequencyOfElements {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of array elements:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int count=0;
        boolean duplicate=false;
        for(int i=0;i<n;i++){
            duplicate=false;
            for(int k=i-1;k>=0;k--){
                if(arr[i]==arr[k]){
                    duplicate=true;
                    break;
                }
            }
            if(duplicate==true){
                continue;
            }
            count=1;
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            System.out.println(arr[i]+" repeated "+count+" times");
        }
    }
}
