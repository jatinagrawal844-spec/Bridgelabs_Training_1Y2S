package gla.com.Java_Method_Level_01;
import java.util.Scanner;
public class Check_Number {
    public static int check(int Number)
    {
        if(Number < 0)
        {
            return -1;
        }
        else if(Number > 0)
        {
            return 1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter any number: ");
        int Number = input.nextInt();

        System.out.println(check(Number));

    }
}
