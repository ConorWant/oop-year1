package lab;

public class Square
{
    private int side;

    public Square(int side)
    {
         this.side = side;
    }

    public int getSide()
    {
        return side;
    }

    public void setSide(int side)
    {
        this.side = side;
    }

    public int getArea()
    {
        return side * side;
    }

    public int getPerimeter()
    {
        return side * 4;
    }

    @Override
    public String toString()
    {
        return "Square has perimeter " + getPerimeter() + " and the area "
                + getArea() + " and the side length " + getSide();
    }
}
