import java.util.*;
public class Q14CountWords {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        String s=sc.nextLine();
        int wordCount=1;
        for(int i=s.length()-1;i>=0;i--){
            char a=s.charAt(i);
            if(a==' '||a=='\n'){
                wordCount++;
            }
        }
        System.out.println("No.of words:"+wordCount);
    }
}
