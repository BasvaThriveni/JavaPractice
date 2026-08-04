package Methods;
import java.util.Scanner;
class Large{
    int largest(int a, int b){
        if(a>b){
            return a;
        }
        else{
            return b;
        }
    }
}
public class Largest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a:");
        int a=sc.nextInt();
        System.out.println("Enter b:");
        int b=sc.nextInt();
        Large obj=new Large();
        int result=obj.largest(a,b);
        System.out.println(result);
    }
}
