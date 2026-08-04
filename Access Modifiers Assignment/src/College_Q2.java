import java.util.Scanner;
public class College_Q2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter college Name:");
        String name=sc.nextLine();
        System.out.println("Enter college location:");
        String location=sc.nextLine();
        Q2_College obj=new Q2_College(name,location);
        System.out.println(obj.collegeName);
        System.out.println(obj.collegeLocation);
    }
}
