package week3;

import java.util.Scanner;

public class StringReverser
{
    public static void main(String[] args)
    {
        System.out.println("STRING REVERSER PROGRAM");
        System.out.println("Please enter your sentence to reverse: ");
        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();
        String[] words = sentence.split(" ");

        StringBuilder reversed_sentence = new StringBuilder();
        for (String word : words)
        {
            reversed_sentence.append(reverseWord(word));
            reversed_sentence.append(" ");
        }
        reversed_sentence.deleteCharAt(reversed_sentence.length()-1);
        System.out.println("your sentence of reversed words is \n" + reversed_sentence.toString());
    }

    private static String reverseWord(String word)
    {
        StringBuilder reversed = new StringBuilder();
        for (int i = word.length() - 1; i >= 0; i--)
        {
            reversed.append(word.charAt(i));
        }
        return reversed.toString();
    }
}
