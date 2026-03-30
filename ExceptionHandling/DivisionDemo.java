package gla.com.ExceptionHandling;
import java.util.Scanner;

public class DivisionDemo {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter first integer: ");
            int a = input.nextInt();

            System.out.print("Enter second integer: ");
            int b = input.nextInt();

            int result = a / b;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        } finally {
            System.out.println("Operation completed");
        }
    }
}
