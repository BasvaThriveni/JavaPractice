import java.util.*;
public class Q15CountLettersDigitsSpecialCharacters {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string:");
        String s=sc.nextLine();
        int letters=0;
        int digits=0;
        int specialChars=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch==' '){
                continue;
            }
            else if(Character.isDigit(ch)){
                digits++;
            }
            else if(Character.isLetter(ch)){
                letters++;
            }
            else{
                specialChars++;
            }

        }
        System.out.println("Total letters(excluding space):"+letters);
        System.out.println("Total digits:"+digits);
        System.out.println("Total special Characters:"+specialChars);
    }
}
