package week4;

import java.text.DecimalFormat;
import java.util.Scanner;

public class SphereCalculations
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of the sphere: ");
        double radius = sc.nextDouble();

        double surfaceArea = 4 * Math.PI * radius * radius;
        double volume = (4 * Math.PI * radius * radius * radius) / 3;

        DecimalFormat fmt = new DecimalFormat("#.0000");

        System.out.println("The volume of the sphere is " + fmt.format(volume));
        System.out.println("The area of the sphere is " + fmt.format(surfaceArea));

    }
}
