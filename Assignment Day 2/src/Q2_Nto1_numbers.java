import java.util.Scanner;
public class Q2_Nto1_numbers {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter n:");
        int n=sc.nextInt();
        for(int i=n;i>0;i--){
            System.out.print(i+" ");
        }
    }
}
