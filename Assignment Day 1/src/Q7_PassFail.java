import java.util.Scanner;
public class Q7_PassFail {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter marks:");
        float marks=sc.nextFloat();
        if(marks>=35){
            System.out.println("pass");
        }
        else{
            System.out.println("fail");
        }
    }
}
