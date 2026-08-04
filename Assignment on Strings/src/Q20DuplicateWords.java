import java.util.*;
public class Q20DuplicateWords {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        String str=sc.nextLine();
        String words[]=str.split(" ");
        int count=0;
        for(int i=0;i<words.length;i++){
            count=0;
            boolean visited=false;
            for(int j=0;j<i;j++){
                if(words[i].equalsIgnoreCase(words[j])){
                    visited=true;
                    break;
                }
            }
            if(visited){
                continue;
            }
            for(int k=i+1;k<words.length;k++){
                if(words[i].equalsIgnoreCase(words[k])){
                    count++;
                }
            }
            if(count>0){
                System.out.println(words[i]);
            }
        }
    }
}
