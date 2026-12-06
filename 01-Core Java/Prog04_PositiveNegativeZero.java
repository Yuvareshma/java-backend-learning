import java.util.Scanner;

public class Prog04_PositiveNegativeZero {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number : ");
        int num = sc.nextInt();
        String res= null;
        if(num==0)
            res="Number is Zero";
        else if(num>0)
            res="Positive number";
        else if(num<0)
            res="Negative number";
        System.out.println(res);
    }
}
