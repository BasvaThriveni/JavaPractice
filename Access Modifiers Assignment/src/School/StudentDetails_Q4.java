package School;
import java.util.Scanner;
public class StudentDetails_Q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter student Id:");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter student name:");
        String name=sc.nextLine();
        Q4_StudentDetails obj=new Q4_StudentDetails(id,name);
        System.out.println("Id:"+obj.studentId+" Name:"+obj.studentName);
    }
}
