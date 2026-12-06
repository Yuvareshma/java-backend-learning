import java.util.Scanner;

public class Prog09_ReverseNumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number : ");
        int num = sc.nextInt();
        int rev=0,dig;
        while(num!=0){
            dig=num%10;
            rev=(rev*10)+dig;
            num/=10;
        }
        System.out.println("Reversed number is : "+rev);
    }

}
