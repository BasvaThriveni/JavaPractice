import java.util.Arrays;

public class StringMethods {
    public static void main(String[] args){
        String s="Hello";
        String s1=new String("Hii");
        //Methods
        System.out.println(s.length());
        System.out.println(s1.length());
        System.out.println(s.charAt(1));
        //System.out.println(s.charAt(25)); string index out of bound exception
        System.out.println(s.indexOf('l')); //2
        System.out.println(s.indexOf('j')); //-1 (not found)
        System.out.println(s.indexOf('o'));
        System.out.println(s.lastIndexOf('l'));
        System.out.println(s.substring(2));
        System.out.println(s.substring(2,3));//ending index will be excluded
        String s5="hello world ";
        System.out.println(s5.trim());//removes unwanted space at starting and ending of the string
        System.out.println(s.replace('l','k'));
        System.out.println(s.startsWith("e"));
        System.out.println(s.startsWith("he",4));//checks if string starts with given string from given index
        System.out.println(s.endsWith("lo"));
        System.out.println(s.isEmpty());
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());
        System.out.println(Arrays.toString(s5.split(" ")));
        String str="Hello@world@everyone@all";
        String arr[]=str.split("@");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        System.out.println(s.toCharArray());
        System.out.println(s.contains("ll"));
    }
}
