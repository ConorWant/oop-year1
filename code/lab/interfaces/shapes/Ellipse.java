package lab.interfaces.shapes;

import java.awt.*;

public class Ellipse extends Rectangle
{

    public Ellipse(int width, int height)
    {
        super(width, height);
    }

    @Override
    public String toString()
    {
        return "Ellipse based on a " + super.toString();
    }

    @Override
    public int getArea()
    {
        return (int) (Math.PI * (super.getArea()/4));
    }

    @Override
    public void paint(Graphics g)
    {
        g.setColor(color);
        g.fillOval(x, y, width, height);
        g.setColor(Color.green);
        g.drawOval(x, y, width, height);

    }

}
