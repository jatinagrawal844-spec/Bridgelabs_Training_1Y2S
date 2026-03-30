package gla.com.ExceptionHandling;
import java.util.InputMismatchException;
import java.util.Scanner;
public class DivideNumber
{
    public static void arithmeticException(double a , double b)
    {
        try
        {
            double result = a/b;
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("Error : Can not divide my Zero");
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try
        {
            System.out.println("Enter two numbers: ");
            double a = input.nextDouble();
            double b = input.nextDouble();

            arithmeticException(a, b);

        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid integers only.");
        } finally {
            input.close();
            System.out.println("Program ended.");
        }
    }
}
