import java.util.Scanner;
public class Q4_ReturnWithArguments {
    static int sum(int a, int b){
        return a+b;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1st number:");
        int n1=sc.nextInt();
        System.out.println("Enter 2nd number");
        int n2=sc.nextInt();
        int res=sum(n1,n2);
        System.out.println(res);

    }
}
