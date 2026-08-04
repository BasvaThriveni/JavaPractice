import java.util.*;
public class Q18Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string1");
        String s1 = sc.nextLine();
        System.out.println("Enter String2");
        String s2 = sc.nextLine();
        char[] str1=s1.toCharArray();
        char[] str2=s2.toCharArray();
        Arrays.sort(str1);
        Arrays.sort(str2);
        int count=0;
        if(s1.length()!=s2.length()){
            System.out.println("not anagram");
            return;
        }
        else{
            for(int i=0;i<s1.length();i++){
                    if(str1[i]==str2[i]){
                        count++;
                }
            }
        }
        if(count==s1.length()){
            System.out.println("Anagram");
        }
        else{
            System.out.println("Not anagram");
        }
    }
}