package lab.interfaces.items;


import lab.interfaces.MyDrawable;

import java.awt.*;

public class Dice implements MyDrawable
{
    private int number;
    private final int sides;
    private int x;
    private int y;
    private Color color;

    public Dice()
    {
        sides = 6;
    }

    public Dice(int sides)
    {
        this.sides = sides;
    }


    public void roll()
    {
        number = (int) (Math.random() * sides + 1);
    }

    public int getNumber()
    {
        return number;
    }

    @Override
    public String toString()
    {
        return "Dice: Current number is " + number;
    }

    @Override
    public void paint(Graphics g)
    {
        g.setColor(Color.black);
        g.fillRect(x, y, 50, 50);
        g.setColor(Color.yellow);
        String str = Integer.toString(this.number);
        g.drawString(str, x + 15, y + 15);
    }

    @Override
    public void setColor(Color color)
    {

    }

    @Override
    public void setLocation(Point point)
    {
        this.x = point.x;
        this.y = point.y;
    }
}

