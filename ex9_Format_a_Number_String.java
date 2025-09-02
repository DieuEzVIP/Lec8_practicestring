package Lec8_Lab;

import java.util.Scanner;

public class ex9_Format_a_Number_String {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a number string: ");
        String number = keyboard.nextLine();

        String formatted = formatWithCommas(number);

        System.out.println("Formatted number: " + formatted);

        keyboard.close();
    }

    public static String formatWithCommas(String number) {
        StringBuilder sb = new StringBuilder(number);

        for (int i = sb.length() - 3; i > 0; i -= 3) {
            sb.insert(i, ",");
        }

        return sb.toString();
    }
}
