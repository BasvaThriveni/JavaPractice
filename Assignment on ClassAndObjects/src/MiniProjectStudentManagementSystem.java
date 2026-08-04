import java.util.*;
class StudentMS{
    Scanner sc=new Scanner(System.in);
    String[] names=new String[10];
    int[] ids=new int[10];
    int[] marks=new int[10];
    String[] courses=new String[10];
    String[] grades=new String[10];
    int count=0;
    void addStudent(){
        if(count==10){
            System.out.println("Database full");
            return;
        }
        System.out.println("Enter student name");
        names[count]=sc.nextLine();
        System.out.println("Enter student id:");
        ids[count]=sc.nextInt();
        System.out.println("Enter marks:");
        marks[count]=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter student course:");
        courses[count]=sc.nextLine();
        count++;
        System.out.println("Student added successfully");
    }
    void deleteStudent(){
        System.out.println("Enter student Id to delete");
        int id=sc.nextInt();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(id==ids[i]){
                found=true;
                for(int j=i;j<count-1;j++){
                    names[j]=names[j+1];
                    ids[j]=ids[j+1];
                    marks[j]=marks[j+1];
                    courses[j]=courses[j+1];
                }
                count--;
                System.out.println("Student deleted successfully");
                break;
            }
        }
        if(!found){
            System.out.println("Student with that id is not found");
        }
    }
    void updateStudent(){
        System.out.println("Enter id of the student");
        int id=sc.nextInt();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(id==ids[i]){
                found=true;
                System.out.println("Enter updated student marks:");
                marks[i]=sc.nextInt();
                System.out.println("Marks updated successfully");
                break;
            }
        }
        if(!found){
            System.out.println("Student not found");
        }
    }
    void calculateGrade(){
        for(int i=0;i<count;i++){
            if(marks[i]>=90){
                grades[i]="A+";
            }
            else if(marks[i]>=75 && marks[i]<90){
                grades[i]="A";
            }
            else if(marks[i]>=60 && marks[i]<75){
                grades[i]="B";
            }
            else if(marks[i]>=35 && marks[i]<60){
                grades[i]="C";
            }
            else{
                grades[i]="FAIL";
            }
        }
    }
    void displayStudent(){
        calculateGrade();
        for(int i=0;i<count;i++){
            System.out.println("\nStudent Name:"+names[i]);
            System.out.println("Student Id:"+ids[i]);
            System.out.println("Course:"+courses[i]);
            System.out.println("Marks:"+marks[i]);
            System.out.println("Grade:"+grades[i]);
        }
    }
}
public class MiniProjectStudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        StudentMS mgnt=new StudentMS();
        int option;
        do{
            System.out.println("\nChoose option:\n1.Add Student\n2.DeleteStudent\n3.Update Student\n4.Display Student\n5.Exit");
            option=sc.nextInt();
            switch(option){
                case 1:
                    mgnt.addStudent();
                    break;
                case 2:
                    mgnt.deleteStudent();
                    break;
                case 3:
                    mgnt.updateStudent();
                    break;
                case 4:
                    mgnt.displayStudent();
                    break;
                case 5:
                    System.out.println("Exiting");
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }while(option!=5);
    }
}
