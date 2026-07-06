import java.util.Scanner;
public class MiniProject_StudentResultManagementSystem {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("==================================\nStudent Result Management System\n=================================");
        System.out.println("Enter no.of students:");
        int n=sc.nextInt();
        int[] studentMarks=new int[n];
        System.out.println("Enter student marks:");
        for(int i=0;i<n;i++){
            studentMarks[i]=sc.nextInt();
        }
        int total=0;
        int highest=studentMarks[0];
        int lowest=studentMarks[0];
        int passCount=0;
        int failCount=0;
        for(int i=0;i<n;i++){
            total+=studentMarks[i];
            if(studentMarks[i]>highest){
                highest=studentMarks[i];
            }
            if(studentMarks[i]<lowest){
                lowest=studentMarks[i];
            }
            if(studentMarks[i]>=35){
                passCount++;
            }
            else{
                failCount++;
            }
        }
        System.out.println("Total marks of the students:"+total);
        double average=(double) total/n;
        System.out.println("Average marks obtained:"+average);
        System.out.println("Highest Marks:"+highest);
        System.out.println("Lowest Marks:"+lowest);
        System.out.println("No.of students passed:"+passCount);
        System.out.println("No.of students failed:"+failCount);
    }
}
