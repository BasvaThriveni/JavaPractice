import java.util.*;
class Student{
    Scanner sc=new Scanner(System.in);
    int studentId;
    String studentName;
    String course;
    Student(){
        System.out.println("Enter student Id:");
        this.studentId=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter student name:");
        this.studentName=sc.nextLine();
        System.out.println("Enter course:");
        this.course=sc.nextLine();
    }
    void display(){
        System.out.println("Student Id:"+studentId);
        System.out.println("Student name:"+studentName);
        System.out.println("Course:"+course);
    }

}
public class Q1StudentInformationSystem {
    public static void main(String[] args) {
        Student st=new Student();
        st.display();
    }
}
