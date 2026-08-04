import java.util.*;
public class Q19ReverseEveryWord {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        String str=sc.nextLine();
        String[] words=str.split(" ");
        for(int i=0;i<words.length;i++){
            StringBuilder s=new StringBuilder(words[i]).reverse();
            System.out.print(s+" ");
        }
    }
}
