package gla.com.Java_Method_Level_01;
import java.util.Scanner;
public class SumOfNumber {
    public static int sum(int n)
    {
        int sum = 0;
        for(int i=0; i <= n; i++)
        {
            sum = sum + i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int n = input.nextInt();

        System.out.println("Sum is :" + sum(n));
    }
}
