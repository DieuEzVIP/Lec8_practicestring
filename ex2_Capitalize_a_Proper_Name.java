package Lec8_Lab;

import java.util.Scanner;

public class ex2_Capitalize_a_Proper_Name {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter string : ");
        String input = keyboard.nextLine();
        input = input.trim();
        String[] words = input.split("\\s+");
        StringBuilder propername = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            String first = word.substring(0, 1).toUpperCase();
            String rest = word.substring(1).toLowerCase();
            propername.append(first).append(rest);
            
            if(i < words.length - 1 )
            {
                propername.append(" ");
            }
        }
        System.out.print("Normalized name : "+propername.toString());
    }
}
