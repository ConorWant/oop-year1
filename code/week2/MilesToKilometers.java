package week2;

import java.util.Scanner;

public class MilesToKilometers
{
    public static void main(String[] args)
    {
            System.out.println("Please enter a distance in miles");
            Scanner s = new Scanner(System.in);
            float miles = s.nextFloat();
            double kilometers = miles * 1.60935;
            System.out.println(miles + " miles is " + kilometers + " kilometers");
    }
}
