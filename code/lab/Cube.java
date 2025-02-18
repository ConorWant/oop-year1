package lab;

public class Cube extends Square
{

    public Cube(int side)
    {
        super(side);
    }

    public int getVolume()
    {
        return this.getSide() * this.getSide() * this.getSide();
    }

    @Override
    public String toString() {
        return "The cube has a volume of " + getVolume() + " and has 6 squares " +
                "each " + super.toString();
    }


}
