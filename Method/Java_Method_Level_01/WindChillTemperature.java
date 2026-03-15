package gla.com.Java_Method_Level_01;

import java.util.Scanner;

public class WindChillTemperature {
    public static double calculateWindChill(double temperature, double windSpeed)
    {
       double windChill = 35.74 + 0.6215 * temperature + (0.4275 * temperature - 35.75) * Math.pow(windSpeed,0.16);
       return windChill;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enteer value of Temperature and Windspeed: ");
        double temp = input.nextDouble();
        double speed = input.nextDouble();

        System.out.println("Chill wind Temperature is: " + calculateWindChill(temp,speed));
    }
}
