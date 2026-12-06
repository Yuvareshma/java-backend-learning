import java.util.Scanner;

public class Prog08_SumOfNumbers {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number : ");
        int num = sc.nextInt();
        int sum = 0;
        int sum1=0;
        // Using for loop
        for (int i = 1; i <= num; i++)
            sum += i;
        System.out.println("using \"for\" loop \n"+ "Sum : " + sum);

        // Using while loop
        while(num!=0){
          sum1+=num;
          num--;
        }
        System.out.println("Using \"while\" loop \n"+ "Sum : " + sum1);
    }
}
