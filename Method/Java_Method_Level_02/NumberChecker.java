package gla.com.Java_Method_Level_02;

import java.util.Scanner;

public class NumberChecker {

    public boolean isPositive(int num) {
        if (num >= 0)
            return true;
        else
            return false;
    }

    public boolean isEven(int num) {
        if (num % 2 == 0)
            return true;
        else
            return false;
    }

    public int compare(int num1, int num2) {
        if (num1 > num2)
            return 1;
        else if (num1 == num2)
            return 0;
        else
            return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];

        NumberChecker obj = new NumberChecker();


        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();

            if (obj.isPositive(numbers[i])) {
                if (obj.isEven(numbers[i])) {
                    System.out.println("Positive Even Number");
                } else {
                    System.out.println("Positive Odd Number");
                }
            } else {
                System.out.println("Negative Number");
            }
        }

        int result = obj.compare(numbers[0], numbers[4]);

        if (result == 1) {
            System.out.println("First element is greater than last element");
        } else if (result == 0) {
            System.out.println("First and last elements are equal");
        } else {
            System.out.println("First element is less than last element");
        }

    }
}
