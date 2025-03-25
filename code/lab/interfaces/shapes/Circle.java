package lab.interfaces.shapes;


import java.awt.*;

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

    @Override
    public void paint(Graphics g)
    {
        g.setColor(color);
        g.fillOval(x , y , 2 * radius, 2 * radius);
        g.setColor(Color.black);
        g.drawOval(x , y , 2 * radius, 2 * radius);
    }
}
