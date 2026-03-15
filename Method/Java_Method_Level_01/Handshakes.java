package gla.com.Java_Method_Level_01;
import java.util.Scanner;
public class Handshakes {
    public static int HandShakes(int No_Student)
    {
        int handshakes =  (No_Student * (No_Student - 1)) / 2;
        return handshakes;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of student: ");
        int No_Student = input.nextInt();

        int h = HandShakes(No_Student);
        System.out.println("Total number of Handshakes: " + h);
    }
}
