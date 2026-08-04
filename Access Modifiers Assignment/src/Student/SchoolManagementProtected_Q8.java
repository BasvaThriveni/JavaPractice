package Student;
import School.Q8_SchoolManagementProtected;
import java.util.Scanner;
public class SchoolManagementProtected_Q8 extends Q8_SchoolManagementProtected {
    SchoolManagementProtected_Q8(String schoolName,String principalName){
            super(schoolName,principalName);
        }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter school name:");
        String schoolName=sc.nextLine();
        System.out.println("Enter principal name:");
        String principalName=sc.nextLine();
        SchoolManagementProtected_Q8 obj=new SchoolManagementProtected_Q8(schoolName,principalName);
        System.out.println(obj.schoolName);
        System.out.println(obj.principalName);
    }
}
