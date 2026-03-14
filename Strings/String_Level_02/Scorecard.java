package gla.com.String_Level_02;
import java.util.Scanner;
public class Scorecard {
    public static int[][] score(int no_student)
    {
        int[][] marks = new int[no_student][3];
        Scanner input = new Scanner(System.in);
        System.out.println("Enter marks of student:");

        for(int i=0; i< no_student; i++)
        {
            marks[i][0] = input.nextInt();
            marks[i][1] = input.nextInt();
            marks[i][2] = input.nextInt();
        }
        return marks;
    }
    public static double[][] result(int[][] marks)
    {
        double[][] result = new double[marks.length][3];
        for(int i=0; i<marks.length; i++)
        {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            double average = total / 3.0;
            double percentage = (total /300.0) *100;

            result[i][0] = total;
            result[i][1] = Math.round(average);
            result[i][2] = Math.round(percentage);

        }
        return result;
    }
    public static String[] cal_grade(double[][] result) {
        String[] grade = new String[result.length];
        for (int i = 0; i < result.length; i++) {

            double percentage = result[i][2];

            if (percentage >= 80)
                grade[i] = "A";
            else if (percentage >= 70)
                grade[i] = "B";
            else if (percentage >= 60)
                grade[i] = "C";
            else if (percentage >= 50)
                grade[i] = "D";
            else if (percentage >= 40)
                grade[i] = "E";
            else
                grade[i] = "R";
        }
        return grade;
    }
    public static void display(int[][] marks, double[][] result, String[] grade) {

        System.out.println("Phy\tChem\tMath\tTotal\tAvg\tPerc\tGrade");
        System.out.println("---------------------------------------------------------------");

        for (int i = 0; i < marks.length; i++) {
            System.out.println(
                    marks[i][0] + "\t" +
                            marks[i][1] + "\t" +
                            marks[i][2] + "\t" +
                            result[i][0] + "\t" +
                            result[i][1] + "\t" +
                            result[i][2] + "\t" +
                            grade[i]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of student");
        int n = input.nextInt();
        int no_student = n;

        int[][] marks = score(no_student);

        double[][] result = result(marks);

        String[] grades = cal_grade(result);

        display(marks, result, grades);
    }

}
