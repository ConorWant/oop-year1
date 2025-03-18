package lab.inheritance;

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


}
