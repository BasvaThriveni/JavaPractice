import java.util.Scanner;
public class Q15_StudentResultSystem {
    Scanner sc=new Scanner(System.in);
    String[] subjects;
    int[] marks;
    void readMarks(int n){
        subjects=new String[n];
        marks=new int[n];
        System.out.println("Enter subject name:");
        for(int i=0;i<n;i++){
            subjects[i]=sc.nextLine();
        }
        for(int i=0;i<n;i++){
            System.out.println("Enter marks in "+subjects[i]);
            marks[i]=sc.nextInt();
        }
    }
    int calculateTotal(int n){
        int totalMarks=0;
        for(int i=0;i<n;i++){
            totalMarks+=marks[i];
        }
        return totalMarks;
    }
    double calculateAverage(int n, int totalMarks){
        double average=(double) totalMarks/n;
        return average;
    }
    void displayGrade(double average){
        if (average>=90){
            System.out.println("Grade: Ex");
        }
        else if(average>=80 && average<90){
            System.out.println("Grade: A");
        }
        else if(average>=70 && average<80){
            System.out.println("Grade: B");
        }
        else if(average>=60 && average<70){
            System.out.println("Grade: C");
        }
        else if(average>=50 && average<60){
            System.out.println("Grade: D");
        }
        else{
            System.out.println("Fail");
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of subjects:");
        int n=sc.nextInt();
        Q15_StudentResultSystem obj=new Q15_StudentResultSystem();
        obj.readMarks(n);
        int totalMarks=obj.calculateTotal(n);
        System.out.println("Total marks : "+totalMarks);
        double avg=obj.calculateAverage(n,totalMarks);
        System.out.println("Average : "+avg);
        obj.displayGrade(avg);
    }
}
