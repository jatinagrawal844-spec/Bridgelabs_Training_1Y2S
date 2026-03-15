package gla.com.Java_Method_Level_01;
import java.util.Scanner;
public class Simple_Interest {
    public static double interest(int principal, double rate, int time)
    {
        double Simple_interest = principal * rate * time;
        return Simple_interest;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter principal amount: ");
        int pri = input.nextInt();
        System.out.println("Enter rate of interest: ");
        double r = input.nextDouble();
        System.out.println("Enter time of interest: ");
        int t = input.nextInt();

        double Simple = interest(pri,r,t);
        System.out.println("Simple Interest is:" + Simple);
    }
}
