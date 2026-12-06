import java.util.Scanner;

public class Prog03_EvenOrOdd {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num=sc.nextInt();
        String res=(num%2==0)?"Even":"Odd";
        System.out.println(num+" is an "+ res+" number");
    }
}
