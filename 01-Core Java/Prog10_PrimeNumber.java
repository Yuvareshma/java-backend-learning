import java.util.Scanner;

public class Prog10_PrimeNumber {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number : ");
        int num = sc.nextInt();
        boolean res=true;
        if(num<=1)
            System.out.println("Not a prime number");
        else{
            for(int i=2;i*i<num;i++){
                if(num%i==0){
                    res=false;
                }
            }
            if(res)
                System.out.println("Prime number");
            else
                System.out.println("Not a prime number");
        }


    }
}
