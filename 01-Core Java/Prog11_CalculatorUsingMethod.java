import java.util.Scanner;

public class Prog11_CalculatorUsingMethod {
        public static int add(int a, int b) {
            return a + b;
        }
        public static int sub(int a, int b) {
            return a - b;
        }

        public static int multiply(int a, int b) {
            return a * b;
        }

        public static int divide(int a, int b) {
            return a / b;
        }

        public static int modulus(int a, int b) {
            return a % b;
        }

    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
        System.out.println("====== CALCULATOR ======\n"+" 1. Addition\n" +
                " 2. Subtraction\n " +
                "3. Multiplication \n 4. Division \n 5. Modulus \n 6. Exit \n");
        int res=0,c=0;

        do {
            boolean hasRes=true;
            System.out.println("Enter your choice : ");
            c=sc.nextInt();
            if(c==6){
                System.out.println("Exiting calculator.....");
            break;}
            if(c<1 || c>6){
                System.out.println("Invalid Option...Choose between 1 to 6");
            continue;}
            System.out.println("Enter first number : ");
            int a = sc.nextInt();
            System.out.println("Enter second number : ");
            int b = sc.nextInt();
            switch (c) {
                case 1:res = add(a, b);break;
                case 2:res=sub(a,b);break;
                case 3:res=multiply(a,b);break;
                case 4:
                {   if(b!=0){
                    res=divide(a,b);break;}
                else{
                    System.out.println("Division by zero not possible!");
                    hasRes=false;
                    }
                break;
                }
                case 5: {
                    if(b!=0){
                        res=modulus(a,b);
                        break;
                    }
                else {
                        System.out.println("Modulus by zero not possible!");
                        hasRes=false;
                    }
                break;
                }
            }
            if(hasRes)
                System.out.println("Result : "+res);
        }while(c!=6);

    }
}
