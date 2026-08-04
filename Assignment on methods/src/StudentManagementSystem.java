import java.util.Scanner;
public class StudentManagementSystem{
    Scanner sc=new Scanner(System.in);
    String[] names=new String[10];
    int[] ids=new int[10];
    int[][] marks=new int[10][3];
    int[] averages=new int[10];
    int totalMarks=0;
    int average;
    int count=0;
    void addStudent(){
        sc.nextLine();
        System.out.println("Enter student name:");
        names[count]=sc.nextLine();
        System.out.println("Enter student id:");
        ids[count]=sc.nextInt();
        System.out.println("Enter student marks in 3 subjects");
        marks[count][0]=sc.nextInt();
        marks[count][1]=sc.nextInt();
        marks[count][2]=sc.nextInt();
        count++;
    }
    void displayStudent(){
        for(int i=0;i<count;i++){
            System.out.println("Student name:"+names[i]);
            System.out.println("Student Id:"+ids[i]);
            System.out.println("Student marks in 3 subjects:");
            for(int j=0;j<3;j++){
                System.out.println(marks[i][j]);
            }
        }
    }
    void calculateTotal(){
        totalMarks=0;
        for(int i=0;i<count;i++){
            for(int j=0;j<3;j++) {
                totalMarks += marks[i][j];
            }
        }
        System.out.println("Total marks of all the students:"+totalMarks);
    }
    void calculateAverage(){
        for(int i=0;i<count;i++){
            totalMarks=0;
            for(int j=0;j<3;j++){
                totalMarks+=marks[i][j];
            }
            System.out.println("Total marks of "+names[i]+" : "+totalMarks);
            averages[i]=totalMarks/3;
            System.out.println("Average  marks of student "+names[i]+" : "+averages[i]);

        }
    }
    void displayGrade(){
        for(int i=0;i<count;i++){
            if(averages[i]>=90){
                System.out.println(names[i]+"'s Grade:A+");
            }
            else if(averages[i]>=80){
                System.out.println(names[i]+"'s Grade: A");
            }
            else if(averages[i]>=70){
                System.out.println(names[i]+"'s Grade: B");
            }
            else if(averages[i]>=60){
                System.out.println(names[i]+"'s Grade :C");
            }
            else if(averages[i]>=50){
                System.out.println(names[i]+"'s Grade: D");
            }
            else{
                System.out.println(names[i]+" is Fail");
            }
        }
    }
    void searchStudent(){
        System.out.println("Enter the id of the student to search");
        int id=sc.nextInt();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(id==ids[i]){
                found=true;
                System.out.println("Student found");
                System.out.println("Student name:"+names[i]);
                for(int j=0;j<3;j++){
                    System.out.println("Student marks in subject "+(j+1)+" :"+marks[i][j]);
                }
                break;
            }
        }
        if(!found){
            System.out.println("Student not found");
        }
    }
    void updateStudent(){
        System.out.println("Enter the id of the student to update");
        int id=sc.nextInt();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(id==ids[i]){
                found=true;
                sc.nextLine();
                System.out.println("Enter correct name:");
                names[i]=sc.nextLine();
                System.out.println("Enter correct id:");
                ids[i]=sc.nextInt();
                System.out.println("Update the marks in 3 subjects");
                for(int j=0;j<3;j++){
                    marks[i][j]=sc.nextInt();
                }
            }
        }
        if(!found){
            System.out.println("No student exists with that Id");
        }
    }
    void deleteStudent(){
        System.out.println("Enter the id of the student to delete:");
        int id=sc.nextInt();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(id==ids[i]){
                found=true;
                for(int j=i;j<count;j++){
                    names[j]=names[j+1];
                    ids[j]=ids[j+1];
                    marks[j]=marks[j+1];
                }
                count--;
                System.out.println("Student deleted successfully");
                break;
            }
        }
        if(!found){
            System.out.println("No student with that id");
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StudentManagementSystem obj = new StudentManagementSystem();
        int op;
        do{
            System.out.println("=========================");
            System.out.println("Student Management System");
            System.out.println("=========================");
            System.out.println("1.Add Student\n2.Display Student\n3.Calculate total\n4.Calculate Average");
            System.out.println("5.Display Grade\n6.Search student\n7.update student\n8.Delete student\n9.Exit");
            op=sc.nextInt();
            switch(op){
                case 1:
                    obj.addStudent();
                    break;
                case 2:
                    obj.displayStudent();
                    break;
                case 3:
                    obj.calculateTotal();
                    break;
                case 4:
                    obj.calculateAverage();
                    break;
                case 5:
                    obj.displayGrade();
                    break;
                case 6:
                    obj.searchStudent();
                    break;
                case 7:
                    obj.updateStudent();
                    break;
                case 8:
                    obj.deleteStudent();
                    break;
                case 9:
                    System.out.println(".....Exiting.....");
            }
        }while(op!=9);
    }
}