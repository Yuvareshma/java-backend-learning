import java.util.Scanner;
public class Prog01_StudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Student name :");
        String name = sc.nextLine();
        System.out.println("Enter age : ");
        int age = sc.nextInt();
        System.out.println("Enter roll number :");
        int roll_no=sc.nextInt();
        System.out.println("Enter percentage :");
        float percentage= sc.nextFloat();
        System.out.println("Enter grade :");
        char grade=sc.next().charAt(0);
        System.out.println("Student Details\n" +
                "Name: "+name+"\n" +
                "Age: "+age+"\n" +
                "Roll Number: "+roll_no+"\n" +
                "Percentage: "+percentage+"\n" +
                "Grade: "+grade);
    }
}
