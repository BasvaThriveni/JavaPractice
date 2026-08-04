import java.util.*;
class StudentDatabase{
    Scanner sc=new Scanner(System.in);
    String studentName;
    int studentId;
    String course;

    StudentDatabase(){
        System.out.println("Enter student name:");
        this.studentName=sc.nextLine();
        System.out.println("Enter student id:");
        this.studentId=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter course:");
        this.course=sc.nextLine();
    }
    void display(){
        System.out.println("Name:"+studentName);
        System.out.println("id:"+studentId);
        System.out.println("course:"+course);
    }
}
public class Q11StudentDatabase {
    public static void main(String[] args) {
        StudentDatabase s1=new StudentDatabase();
        s1.display();
        StudentDatabase s2=new StudentDatabase();
        s2.display();
        StudentDatabase s3=new StudentDatabase();
        s3.display();

    }
}
