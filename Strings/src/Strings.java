public class Strings {
    public static void main(String[] args){
        String s="Hello";
        String s1=new String("Hii");
        String s2="Hello";
        System.out.println(s);
        System.out.println(s1);
        System.out.println(s==s2);//true
        System.out.println(s==s1);//false
        //String concatenation: +
        System.out.println(s+10+" world");// Hello10 world
        System.out.println(s+" world");//Hello world
        System.out.println(10+20+s+" world");//30Hello world
        System.out.println(s+" world"+10+20);//Hello world1020
        System.out.println(s+10+20+" world"); //Hello1020 world

        //string hashcode - to get address of string's object in decimal value
        System.out.println(s.hashCode());//69609650
        System.out.println(s1.hashCode());//72552
    }
}
