package gla.com.Java_Method_Level_02;

import java.util.Scanner;

public class SumOfNumber {
    public static int SumbyFormula(int number)
    {
        int sum = number * (number + 1) / 2;
        return sum;
    }
    public static int sumbyRecursion(int number)
    {
        if(number == 1)
        {
            return 1;
        }
        return number + sumbyRecursion(number - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();

        if(n <= 0)
        {
            System.out.println("Number is not a Natural Number.");
            return;
        }

        int recursiveSum = sumbyRecursion(n);
        int formulaSum = SumbyFormula(n);
        System.out.println("Sum using Recursion: " + recursiveSum);
        System.out.println("Sum using Formula: " + formulaSum);

        if(recursiveSum == formulaSum)
        {
            System.out.println("Both results are correct and equal.");
        }
        else
        {
            System.out.println("Results are not equal.");
        }
    }
}
