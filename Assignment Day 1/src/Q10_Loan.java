import java.util.Scanner;
public class Q10_Loan {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter monthly salary:");
        int monthly_salary=sc.nextInt();
        if(monthly_salary>=30000){
            System.out.println("loan approved");
        }
        else{
            System.out.println("loan rejected");
        }
    }
}
