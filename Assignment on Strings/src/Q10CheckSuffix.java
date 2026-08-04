import java.util.Scanner;
public class Q10CheckSuffix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        String s=sc.nextLine();
        //System.out.println("Enter the suffix");
        String suffix =".pdf";
        if(s.endsWith(suffix)){
            System.out.println("Valid pdf file");
        }
        else{
            System.out.println("invalid pdf file");
        }
    }
}
