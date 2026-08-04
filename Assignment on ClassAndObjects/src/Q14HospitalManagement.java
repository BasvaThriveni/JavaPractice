import java.util.*;
class HospitalManagement{
    Scanner sc=new Scanner(System.in);
    String patientName;
    int patientId;
    String disease;

    HospitalManagement(){
        System.out.println("\nEnter patient name:");
        this.patientName=sc.nextLine();
        System.out.println("Enter patient Id:");
        this.patientId=sc.nextInt();
        sc.nextLine();
        System.out.println("Disease:");
        this.disease=sc.nextLine();
    }
    void display(){
        System.out.println("\nPatient name:"+patientName);
        System.out.println("Patient Id:"+patientId);
        System.out.println("Disease:"+disease);
    }
}
public class Q14HospitalManagement {
    public static void main(String[] args) {
        HospitalManagement patient1=new HospitalManagement();
        HospitalManagement patient2=new HospitalManagement();
        HospitalManagement patient3=new HospitalManagement();
        patient1.display();
        patient2.display();
        patient3.display();
    }
}
