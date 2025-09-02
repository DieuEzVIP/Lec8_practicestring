package Lec8_Lab;

import java.util.Scanner;

public class ex1_Revers_the_Words_in_a_Sentence {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter string : ");
        String input = keyboard.nextLine();

        String[] words = input.split(" ");// tách chuổi bởi dấu cách 
        StringBuilder reversed = new StringBuilder();
        
        for(int i = words.length - 1 ; i>=0 ; i--)
        {
            reversed.append(words[i]);
            
            if(i!=0)
            {
                reversed.append(" ");
            }
        }
            System.out.println("String after reserved : "+ reversed.toString());
    }
}
 