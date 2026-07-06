import java.util.Scanner;
public class Q20_BankTransaction {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of monthly deposits");
        int n=sc.nextInt();
        int[] deposits=new int[n];
        System.out.println("Enter the deposits month wise:");
        for(int i=0;i<n;i++){
            deposits[i]=sc.nextInt();
        }
        int total_deposits=0;
        int highest=deposits[0];
        int lowest=deposits[0];
        for(int i=0;i<n;i++){
            total_deposits+=deposits[i];
            if(deposits[i]<lowest){
                lowest=deposits[i];
            }
            if(deposits[i]>highest){
                highest=deposits[i];
            }
        }
        double average=(double) total_deposits/n;
        System.out.println("Total deposits:"+total_deposits);
        System.out.println("Average deposits:"+average);
        System.out.println("Highest deposit:"+highest);
        System.out.println("Lowest deposit:"+lowest);
    }
}
