import java.util.Scanner;
public class Q11_Grade {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter student marks:");
        int marks=sc.nextInt();
        if(marks>=90 && marks<=100){
            System.out.println("Grade A");
        }
        else if(marks>=80 && marks<90){
            System.out.println("Grade B");
        }
        else if(marks>=70 && marks<80){
            System.out.println("Grade C");
        }
        else if(marks>=60 && marks<70){
            System.out.println("Grade D");
        }
        else if(marks>=35 && marks<60){
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }
    }
}
