package gla.com.String_Level_02;

import java.util.Scanner;

public class Vowel_Consonant {
    public static int[] countVowelConsonant(String str)
    {
        int VowelCount = 0;
        int ConsonantCount = 0;
        for(int i=0; i<str.length(); i++)
        {
            char ch = str.charAt(i);
            if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch=='U' || ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
            {
                VowelCount++;
            }
            else
            {
                ConsonantCount++;
            }
        }
        return new int[]{VowelCount,ConsonantCount};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your String:");
        String s = input.nextLine();

        int[] result = countVowelConsonant(s);

        System.out.println("Vowels: " + result[0]);
        System.out.println("Consonants: " + result[1]);
    }
}
