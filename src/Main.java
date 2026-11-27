public class Main {
    public static void main(String[] args) {

        int marks = 101;

        if(marks >= 0 && marks <= 100) {
            if(marks >= 90) {
                System.out.println("Grade : A");
            }
            else if(marks >= 75) {
                System.out.println("Grade : B");
            }
            else if(marks >= 60) {
                System.out.println("Grade : C");
            }
            else if(marks >= 40) {
                System.out.println("Grade : D");
            }
            else {
                System.out.println("FAIL");
            }
        }
        else {
            System.out.println("Invalid Marks");
        }
    }
}
