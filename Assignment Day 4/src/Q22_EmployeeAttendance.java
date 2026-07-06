import java.util.Scanner;
public class Q22_EmployeeAttendance {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        char[] attendance=new char[30];
        System.out.println("Enter attendance of the employee: 'P' if present, 'A' if absent ");
        for(int i=0;i<30;i++){
            attendance[i]=sc.next().charAt(0);
        }
        int presentDays=0;
        int absentDays=0;
        double percentage=0;
        for(int i=0;i<30;i++){
            if(attendance[i]=='p' || attendance[i]=='P'){
                presentDays++;
            }
            else{
                absentDays++;
            }
        }
        percentage=((double)presentDays/30)*100;
        System.out.println("Total present days:"+presentDays);
        System.out.println("Total absent days:"+absentDays);
        System.out.println("Attendance percentage:"+percentage);
    }
}
