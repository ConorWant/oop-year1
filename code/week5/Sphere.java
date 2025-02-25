package week5;


import java.util.ArrayList;
import java.util.Scanner;

public class Sphere
{
    private int diameter;
    private float radius;
    static ArrayList<Integer> diameters = new ArrayList<>();


    public Sphere()
    {
    }

    public static void setDiameters(int amountSpheres)
    {

        for (int i = 0; i < amountSpheres; i++)
        {
            Scanner in = new Scanner(System.in);
            System.out.println("Enter the diameter of sphere " + (i + 1) + ":");
            int diameter = in.nextInt();
            diameters.add(diameter);
        }
    }

    public static void createSpheres(int amountSpheres)
    {
        Sphere[] spheres = new Sphere[amountSpheres];
        for (int i = 0; i < amountSpheres; i++)
        {
            spheres[i] = new Sphere();
            spheres[i].setDiameter(diameters.get(i));
            System.out.println(spheres[i].toString());
        }
    }


    public int getDiameter()
    {

        return diameter;
    }

    public void setDiameter(int diameter)
    {
        this.diameter = diameter;
    }

    public float getRadius(int diameter)
    {
        this.radius = (float) diameter / 2;
        return radius;
    }

    public double getSurfaceArea(float radius)
    {
        this.radius = radius;
        return 4 * Math.PI * this.radius * this.radius;
    }
    public double getVolume(float radius)
    {
        this.radius = radius;
        return (4 * Math.PI * this.radius * this.radius * this.radius) / 3;
    }

    @Override
    public String toString()
    {
        return "The sphere has a diameter of " + getDiameter() + ", a radius of " + getRadius(diameter) +
                ", a surface area of " + getSurfaceArea(radius) + " and a volume of " + getVolume(radius);
    }
}
