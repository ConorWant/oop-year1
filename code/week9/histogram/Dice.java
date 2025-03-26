package week9.histogram;


import java.util.ArrayList;

public class Dice
{
    private int roll_value;

    public int getSides()
    {
        return sides;
    }

    public void setSides(int sides)
    {
        this.sides = sides;
    }

    private int sides;


    public Dice(int sides)
    {
        this.sides = sides;
    }


    public int roll()
    {
        roll_value = (int) (Math.random() * sides + 1);
        return roll_value;
    }

    public int sum(ArrayList<Integer> list)
    {
        int sum = 0;
        for (int i = 0; i < 3; i++)
        {
            sum += list.get(i);
        }
        return sum;
    }

    public float avg(ArrayList<Integer> list)
    {
        float sum = 0;
        for (int i = 0; i < 3; i++)
        {
            sum += list.get(i);
        }
        float avg =  sum / 3;
        return avg;
    }
}

