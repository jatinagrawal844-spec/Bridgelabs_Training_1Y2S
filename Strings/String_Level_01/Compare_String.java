package gla.com.String_Level_01;

import java.util.Scanner;

public class Compare_String
    {
        public static void main (String[]args)
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter first String:");
            String str1 = sc.nextLine();
            System.out.println("Enter second String:");
            String str2 = sc.nextLine();

            boolean bycharAt = true;

            if (str1.length() != str2.length())
            {
                bycharAt = false;
            }
            else
            {
                for (int i = 0; i < str1.length(); i++)
                {
                    if (str1.charAt(i) != str2.charAt(i))
                    {
                        bycharAt = false;
                        break;
                    }
                }
            }
            boolean byequal = str1.equals(str2);

            System.out.println("Result by charAt:" + bycharAt);
            System.out.println("Result by equals:" + byequal);
        }
    }

