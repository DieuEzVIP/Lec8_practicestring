package Lec8_Lab;

import java.util.Scanner;

public class ex8_Create_an_Acronym {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a phrase: ");
        String phrase = keyboard.nextLine();

        String acronym = createAcronym(phrase);

        System.out.println("Acronym: " + acronym);

        keyboard.close();
    }

    public static String createAcronym(String phrase) {
        String[] words = phrase.split("\\s+"); 
        StringBuilder acronym = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                acronym.append(Character.toUpperCase(word.charAt(0))); 
            }
        }

        return acronym.toString();
    }
}
