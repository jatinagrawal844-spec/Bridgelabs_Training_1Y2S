package gla.com.String_Level_01;

import java.util.Scanner;

public class Lowercase
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter any String:");
        String str = input.nextLine();
        String str2 = str.toLowerCase();
        System.out.println(str2);
    }
}
