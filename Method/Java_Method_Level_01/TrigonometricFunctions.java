package gla.com.Java_Method_Level_01;

import java.util.Scanner;

public class TrigonometricFunctions {

    static void calculateTrig(double degree) {

        double radians = Math.toRadians(degree);

        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);

        System.out.println("Sine: " + sine);
        System.out.println("Cosine: " + cosine);
        System.out.println("Tangent: " + tangent);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter angle in degrees: ");
        double degree = sc.nextDouble();

        calculateTrig(degree);
    }
}