package gla.com.Java_Method_Level_01;

import java.util.Scanner;

public class Smallest_Largest {
    public static void compare(int a, int b, int c)
    {
        int smallest = a;
        int largest = a;
        if (b < smallest) {
            smallest = b;
        }
        if (c < smallest) {
            smallest = c;
        }

        if (b > largest) {
            largest = b;
        }
        if (c > largest) {
            largest = c;
        }
        System.out.println("Smallest number: " + smallest);
        System.out.println("Largest number: " + largest);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter 3 number:");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        compare(a,b,c);
    }
}
