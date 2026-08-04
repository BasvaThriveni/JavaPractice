import java.util.*;
public class StudentRegistrationSystemMiniProject {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter student name:");
        String name=sc.nextLine();
        for(int i=0;i<name.length();i++){
            char letter=name.charAt(i);
            if(Character.isDigit(letter)){
                System.out.println("Name should not contain digits");
                return;
            }
        }

        System.out.println("Enter Email Id:");
        String email=sc.nextLine();
        if(email.endsWith("@gmail.com")){
            System.out.println("Valid Email address");
        }
        else{
            System.out.println("Invalid email");
            return;
        }
        System.out.println("Enter mobile no:");
        long mobile=sc.nextLong();
        if(Long.toString(mobile).length()!=10){
            System.out.println("Mobile no. should consists of 10 digits");
            return;
        }
        sc.nextLine();
        System.out.println("Enter Course name:");
        String course=sc.nextLine();
        course=course.toUpperCase();

        System.out.println("Registration successful");
        System.out.println("Name:"+name);
        System.out.println("Mobile:"+mobile);
        System.out.println("Email Id:"+email);
        System.out.println("Course:"+course);

    }
}
