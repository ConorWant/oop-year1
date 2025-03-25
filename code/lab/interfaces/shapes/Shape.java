package lab.interfaces.shapes;

import lab.interfaces.MyDrawable;

import java.awt.*;

abstract class Shape implements MyDrawable
{
    private int sides;
    protected Color color;
    protected int x;
    protected int y;

    public Shape(int sides)
    {
        this.sides = sides;
    }

    public int getSides()
    {
        return sides;
    }

    public void setSides(int sides)
    {
        this.sides = sides;
    }

    abstract public int getArea();

    @Override
    public String toString()
    {
        return ", area is " + getArea() + ", the number of sides is " + getSides();
    }

    @Override
    public void setColor(Color color)
    {
        this.color = color;
    }

    @Override
    public void setLocation(Point point)
    {
        this.x = point.x;
        this.y = point.y;
    }
}
