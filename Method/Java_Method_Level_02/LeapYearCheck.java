package gla.com.Java_Method_Level_02;

import java.util.Scanner;

public class LeapYearCheck {

    public static boolean isLeapYear(int year)
    {
        if(year < 1582)
        {
            return false;
        }

        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
        {
            return true;
        }

        return false;
    }

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = input.nextInt();

        if(year < 1582)
        {
            System.out.println("Leap year calculation works only for year >= 1582.");
        }
        else if(isLeapYear(year))
        {
            System.out.println(year + " is a Leap Year.");
        }
        else
        {
            System.out.println(year + " is not a Leap Year.");
        }
    }
}
