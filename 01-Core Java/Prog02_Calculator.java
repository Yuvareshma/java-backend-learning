import java.util.Scanner;

public class Prog02_Calculator {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter first number: ");
        int num1=sc.nextInt();
        System.out.println("Enter second number: ");
        int num2=sc.nextInt();
        System.out.println("Addition : "+(num1+num2)+"\n"+
                "Subtraction : "+(num1-num2)+"\n"+
                "Multiplication : "+(num1*num2)+"\n"+
                "Division : "+(num1/num2)+"\n"+
                "Modulus : "+(num1%num2)+"\n");
    }
}
