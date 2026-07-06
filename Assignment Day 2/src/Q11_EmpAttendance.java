import java.util.Scanner;
public class Q11_EmpAttendance {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter employee Id: ");
        int id=sc.nextInt();
        int count=0;
        while(id!=0){
            count++;
            id=sc.nextInt();
        }
        System.out.print("Total employees:"+count);
    }
}
