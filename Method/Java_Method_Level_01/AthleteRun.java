package gla.com.Java_Method_Level_01;
import java.util.Scanner;
public class AthleteRun {
    public static double Rounds(int a, int b, int c)
    {
        int perameter = a + b + c;
        double No_round = 5000/perameter;
        return No_round;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter sides of Triangle:");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        System.out.println("Number of Rounds need to complete 5 Km : " + Rounds(a,b,c));
    }
}
