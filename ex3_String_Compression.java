package Lec8_Lab;

import java.util.Scanner;

public class ex3_String_Compression {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter string : ");
        String input = keyboard.nextLine();
        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 1; i < input.length(); i++) {
            if (input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(input.charAt(i - 1)).append(count);
                count = 1; // reset lại counter cho ký tự mới
            }
        }

        // Thêm ký tự cuối cùng và số lần lặp của nó
        compressed.append(input.charAt(input.length() - 1)).append(count);

        System.out.println("Compressed string: " + compressed.toString());

        keyboard.close();
    }
}
