package Lec8_Lab;

import java.util.Scanner;

public class ex10_Find_the_Longest_Common_Substring {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = keyboard.nextLine();

        System.out.print("Enter second string: ");
        String s2 = keyboard.nextLine();

        String lcs = longestCommonSubstringBrute(s1, s2);

        System.out.println("Longest common substring: " + (lcs.isEmpty() ? "(none)" : lcs));

        keyboard.close();
    }

    public static String longestCommonSubstringBrute(String a, String b) {
        if (a == null || b == null || a.isEmpty() || b.isEmpty()) return "";

        String shortStr = a.length() <= b.length() ? a : b;
        String longStr  = a.length() <= b.length() ? b : a;

        int n = shortStr.length();

        for (int len = n; len > 0; len--) {
            for (int i = 0; i + len <= n; i++) {
                String sub = shortStr.substring(i, i + len);
                if (longStr.contains(sub)) {
                    return sub; 
                }
            }
        }
        return "";
    }
}
