package lab.inheritance;


public class Circle extends Shape
{
    private int radius;

    public Circle(int radius) {
        super(0);
        this.radius = radius;
    }

    @Override
    public int getArea() {
        return (int) Math.PI * radius * radius;
    }

    @Override
    public String toString()
    {
        return "Circle with radius " + radius + super.toString();
    }
}
