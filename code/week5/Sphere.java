package week5;

public class Sphere
{
    private int diameter;
    private double radius;
    private double area;
    private double volume;

    public Sphere(int diameter)
    {
        this.diameter = diameter;
    }

    public int getDiameter()
    {
        return diameter;
    }

    public void setDiameter(int diameter)
    {
        this.diameter = diameter;
    }

    public double getRadius(int diameter)
    {
        return (double) diameter / 2;
    }

    public double getSurfaceArea(double radius)
    {
        return 4 * Math.PI * this.radius * this.radius;
    }
    public double getVolume(double radius)
    {
        return (4 * Math.PI * this.radius * this.radius * this.radius) / 3;
    }

    @Override
    public String toString()
    {
        return "The sphere has a radius of " + getRadius(diameter) + " a surface area of " + getSurfaceArea(radius) + " and a volume of " + getVolume(radius);
    }
}
