package OOPs;
//this is overloading and compile or static polymorphism = same name of method but different no.of parameters, different types of parameters and different order of parameters
public class Polymorphism {
    void show(int a){
        System.out.println("This is class Exam");
    }
    void show(int a, int b){
        System.out.println("class with 2parameters");
    }
    void show(String str){
        System.out.println("class with string parameter");
    }
    void show(int a, String str){
        System.out.println("one int and one string parameter");
    }
    void show(String str, int a){
        System.out.println("string and integer parameters");
    }
    public static void main(String[] args) {

    }
}
