import java.util.Scanner;
public class Q14_Calculator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 1st number:");
        int n1=sc.nextInt();
        System.out.println("enter 2nd number:");
        int n2=sc.nextInt();
        System.out.println("enter operator");
        char operator=sc.next().charAt(0);
        switch(operator){
            case '+':
                System.out.println("Result:"+n1+"+"+n2+"="+(n1+n2));
                break;
            case '-':
                System.out.println("Result:"+n1+"-"+n2+"="+(n1-n2));
                break;
            case '*':
                System.out.println("Result:"+n1+"*"+n2+"="+(n1*n2));
                break;
            case '/':
                System.out.println("Result:"+n1+"/"+n2+"="+(n1/n2));
                break;
            default:
                System.out.println("invalid operator");
                break;
        }


    }
}
