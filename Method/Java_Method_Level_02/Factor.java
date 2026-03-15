package gla.com.Java_Method_Level_02;

import java.util.Scanner;
import java.util.Arrays;

public class Factor {
    public static int[] factor(int number)
    {
        int count = 0;
        for(int i=1; i<=number; i++)
        {
            if(number % i == 0)
            {
                count++;
            }
        }
        int[] fact = new int[count];
        int index = 0;
        for(int i=1; i<=number; i++)
        {
            if(number % i == 0)
            {
                fact[index] = i;
                index++;
            }
        }
        return fact;
    }
    public static int sumfactor(int[] fact)
    {
        int sum = 0;
        for(int i=0; i<fact.length; i++)
        {
            sum = sum + fact[i];
        }
        return sum;
    }
    public static int proFactor(int[] fact)
    {
        int pro = 1;
        for(int i=0; i<fact.length; i++)
        {
            pro = pro * fact[i];
        }
        return pro;
    }
    public static int squareSum(int[] fact)
    {
        int sum =0;
        for(int i=0; i < fact.length; i++)
        {
            sum = sum + (fact[i] * fact[i]);
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int number = input.nextInt();
        int[] fact = factor(number);
        System.out.println("Factor : " + Arrays.toString(fact));
        System.out.println("Sum of Factors : " + sumfactor(fact));
        System.out.println("Product of Factors : " + proFactor(fact));
        System.out.println("Sum of Square of Factor : " + squareSum(fact));
    }
}
