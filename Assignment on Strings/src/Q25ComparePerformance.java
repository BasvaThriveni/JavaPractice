import java.util.*;
public class Q25ComparePerformance {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long start1=System.currentTimeMillis();
        String s="";
        for(int i=1;i<=1000;i++){
            s=s+"Java";
        }
        long end1=System.currentTimeMillis();
        System.out.println("Time taken by String:"+(end1-start1)+"ms");
        long start2=System.currentTimeMillis();
        StringBuilder sb=new StringBuilder();
        for(int i=1;i<=1000;i++){
            sb.append("Java");
        }
        long end2=System.currentTimeMillis();
        System.out.println("Time taken by string:"+(end2-start2)+"ms");
        long start3=System.currentTimeMillis();
        StringBuffer sf=new StringBuffer();
        for(int i=1;i<=1000;i++){
            sf.append("Java");
        }
        long end3=System.currentTimeMillis();
        System.out.println("Time taken by string:"+(end3-start3)+"ms");
        System.out.println(s);
        System.out.println(sb);
        System.out.println(sf);
    }
}
