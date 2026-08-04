//Question 2: College Information (public)
//Problem Statement
//A college wants everyone to know its name and location.
//Create a College class.
//Variables
//collegeName
//location
//
//Make both variables public.
//Access them from another class.
//Input
//College Name : ABC Engineering College
//
//Location : Hyderabad
//
//Expected Output
//College Name : ABC Engineering College
//
//Location : Hyderabad
public class Q2_College {
    public String collegeName;
    public String collegeLocation;

    Q2_College(String collegeName, String collegeLocation){
        this.collegeName=collegeName;
        this.collegeLocation=collegeLocation;
    }
}
