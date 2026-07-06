import java.util.Scanner;
public class Q17_StudentAttendance {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no.of students:");
        int n=sc.nextInt();
        int[] marks=new int[n];
        System.out.println("Enter marks. Enter -1 if absent:");
        int i=0;
        do{
            marks[i]=sc.nextInt();
            i++;
        }while(i<n);
        int total=0;
        i=0;
        do{
            if(marks[i]==-1){
                i++;
                continue;
            }
            total+=marks[i];
            i++;
        }while(i<n);
        System.out.println("Total marks:"+total);
    }
}
