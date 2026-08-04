import java.util.*;
public class Q28FileExtensionChecker {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the file name:");
        String fileName=sc.nextLine();
        if(fileName.endsWith(".pdf")){
            System.out.println("PDF Document");
        }
        else if(fileName.endsWith(".docx")){
            System.out.println("docx file");
        }
        else if(fileName.endsWith(".xlsx")){
            System.out.println("excel file");
        }
        else if(fileName.endsWith(".png")||fileName.endsWith(".jpg")||fileName.endsWith(".jpeg")){
            System.out.println("Image");
        }
        else{
            System.out.println("Unknown file type");
        }
    }
}
