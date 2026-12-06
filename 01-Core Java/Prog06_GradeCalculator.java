import java.util.Scanner;

public class Prog06_GradeCalculator {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter mark of the student : ");
        int mark = sc.nextInt();
        if(mark<0 || mark >100)
            System.out.println("Mark mentioned is invalid");
        else if(mark >0 && mark <40)
            System.out.println("Grade : Failed");
        else if(mark >40 && mark <59)
            System.out.println("Grade : E");
        else if(mark >60 && mark <69)
            System.out.println("Grade : D");
        else if(mark >70 && mark <79)
            System.out.println("Grade : C");
        else if(mark >80 && mark <89)
            System.out.println("Grade : B");
        else if(mark >90 && mark <100)
            System.out.println("Grade : A");
    }

}
