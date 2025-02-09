package week2;

import java.util.Scanner;

public class Fraction
{
    public static void main(String[] args)
    {
        System.out.println("Please enter a fraction: ");
        Scanner sc = new Scanner(System.in);
        String fraction = sc.nextLine();
        char numerator = fraction.charAt(0);
        char denominator = fraction.charAt(2);
        int num = Character.getNumericValue(numerator);
        int den = Character.getNumericValue(denominator);

        double decimalEquivalent = (double) num / den;
        System.out.println(fraction + " is equivalent to " + decimalEquivalent);
    }
}
