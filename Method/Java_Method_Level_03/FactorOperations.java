package gla.com.Java_Method_Level_03;

import java.util.Scanner;

public class FactorOperations {

    public int[] findFactors(int num) {
        int count = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                factors[index++] = i;
            }
        }

        return factors;
    }

    public int findGreatestFactor(int[] factors) {
        return factors[factors.length - 1];
    }

    public int findSum(int[] factors) {
        int sum = 0;
        for (int f : factors) {
            sum += f;
        }
        return sum;
    }

    public int findProduct(int[] factors) {
        int product = 1;
        for (int f : factors) {
            product *= f;
        }
        return product;
    }

    public double findProductOfCubes(int[] factors) {
        double product = 1;
        for (int f : factors) {
            product *= Math.pow(f, 3);
        }
        return product;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FactorOperations obj = new FactorOperations();

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int[] factors = obj.findFactors(num);

        System.out.print("Factors: ");
        for (int f : factors) {
            System.out.print(f + " ");
        }
        System.out.println();


        System.out.println("Greatest Factor: " + obj.findGreatestFactor(factors));
        System.out.println("Sum of Factors: " + obj.findSum(factors));
        System.out.println("Product of Factors: " + obj.findProduct(factors));
        System.out.println("Product of Cubes of Factors: " + obj.findProductOfCubes(factors));

    }
}
