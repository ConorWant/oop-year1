package week5;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MultiSphere
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        System.out.println("How many spheres would you like?");
        int amountSpheres = in.nextInt();

            try
            {
                Sphere.setDiameters(amountSpheres);
                Sphere.createSpheres(amountSpheres);
            }
            catch (NegativeArraySizeException | InputMismatchException e)
            {
                System.out.println("Please enter a positive integer");
            }

    }
}
