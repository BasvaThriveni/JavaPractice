import java.util.Scanner;
public class Q11_StudentMarksSystem {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] studentMarks=new int[10];
        System.out.println("Enter student marks:");
        for(int i=0;i<10;i++){
            studentMarks[i]=sc.nextInt();
        }
        int total=0;
        for(int i=0;i<10;i++){
            total+=studentMarks[i];
        }
        System.out.println("Total Marks:"+total);
        double average=(double) total/10;
        System.out.println("Average marks:"+average);
        int highest=studentMarks[0];
        for(int i=0;i<10;i++){
            if(studentMarks[i]>highest){
                highest=studentMarks[i];
            }
        }
        System.out.println("Highest marks:"+highest);
        int lowest=studentMarks[0];
        for(int i=0;i<10;i++){
            if(studentMarks[i]<lowest){
                lowest=studentMarks[i];
            }
        }
        System.out.println("Lowest marks:"+lowest);
    }
}
