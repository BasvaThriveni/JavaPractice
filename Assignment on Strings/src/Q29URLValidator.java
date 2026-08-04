import java.util.*;
public class Q29URLValidator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the url");
        String url=sc.nextLine();
        if(url.startsWith("https://www.") && url.indexOf(".",12)!=-1 && !url.endsWith(".")){
            System.out.println("Valid URL");
        }
        else{
            System.out.println("Invalid URL");
        }
    }
}
