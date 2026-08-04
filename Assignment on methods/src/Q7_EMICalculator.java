import java.util.Scanner;
public class Q7_EMICalculator {
    static double calculateEMI(double loanAmount, int years){
        return (loanAmount/years);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter loan amount:");
        double amt=sc.nextDouble();
        System.out.println("Enter no.of years:");
        int years=sc.nextInt();
        double emi=calculateEMI(amt,years);
        System.out.println("yearly EMI:"+emi);
    }
}
