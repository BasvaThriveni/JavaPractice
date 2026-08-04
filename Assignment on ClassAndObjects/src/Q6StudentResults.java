import java.util.*;
class Students{
    Scanner sc=new Scanner(System.in);
    String[] studentName;
    int[] marks;
    String[] result;
    Students(int n){
        studentName=new String[n];
        System.out.println("Enter student names:");
        for(int i=0;i<n;i++){
            studentName[i]=sc.nextLine();
        }
        marks=new int[n];
        result=new String[n];
        System.out.println("Enter marks:");
        for(int i=0;i<n;i++){
            marks[i]=sc.nextInt();
            if(marks[i]>=35){
                result[i]="Pass";
            }
            else{
                result[i]="false";
            }
        }
    }
    void display(int n){
        for(int i=0;i<n;i++){
            System.out.println("Name:"+studentName[i]+" marks: "+marks[i]+" result: "+result[i]);
        }
    }
}
public class Q6StudentResults {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of students:");
        int n=sc.nextInt();
        Students student=new Students(n);
        student.display(n);
    }
}
