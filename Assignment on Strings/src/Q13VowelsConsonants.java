import java.util.*;
public class Q13VowelsConsonants {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter string");
        String s=sc.nextLine();
        int vowelCount=0;
        int consonantCount=0;
        for(int i=s.length()-1;i>=0;i--){
            char a=s.charAt(i);
            if(a=='a'||a=='e'||a=='i'||a=='o'||a=='u'||a=='A'||a=='E'||a=='I'||a=='O'||a=='U'){
                vowelCount++;
            }
            else if(a==' '){
                continue;
            }
            else{
                consonantCount++;
            }
        }
        System.out.println("No.of vowels:"+vowelCount);
        System.out.println("No.of consonants:"+consonantCount);
    }
}
