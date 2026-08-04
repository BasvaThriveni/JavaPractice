import java.util.*;
public class Q16RemoveDuplicateCharacters {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string:");
        String s=sc.nextLine();
        char[] chr=new char[s.length()];
        int count;
        for(int i=0;i<s.length();i++){
            count=0;
            for(int j=0;j<i;j++){
                if(s.charAt(i)==s.charAt(j)){
                    count++;
                }
            }
            if(count==0){
                System.out.print(s.charAt(i));
            }
        }
    }
}
