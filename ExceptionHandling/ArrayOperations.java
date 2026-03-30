package gla.com.ExceptionHandling;
import java.util.Scanner;
public class ArrayOperations
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter size of array: ");
            int size = input.nextInt();

            int[] arr = null;

            if (size > 0) {
                arr = new int[size];

                System.out.println("Enter array elements:");
                for (int i = 0; i < size; i++) {
                    arr[i] = input.nextInt();
                }
            }

            System.out.print("Enter index: ");
            int index = input.nextInt();

            int value = arr[index];
            System.out.println("Value at index " + index + ": " + value);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index!");
        } catch (NullPointerException e) {
            System.out.println("Array is not initialized!");
        }
    }
}
