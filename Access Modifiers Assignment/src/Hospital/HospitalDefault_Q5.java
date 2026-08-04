package Hospital;
import java.util.Scanner;
public class HospitalDefault_Q5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter hospital name:");
        String name=sc.nextLine();
        System.out.println("Enter hospital city:");
        String city=sc.nextLine();
        Q5_HospitalDefault obj=new Q5_HospitalDefault(name,city);
        System.out.println(obj.hospitalName);
        System.out.println(obj.hospitalCity);
    }
}
