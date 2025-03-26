package week9.histogram;

import java.util.Arrays;

public class Histogram
{
    private int[] values;
    private int dataPoints;
    private int range;
    private int sides;

    public Histogram()
    {

    }

    public Histogram(int dataPoints)
    {
        this.dataPoints = dataPoints;
    }

    public int getDataPoints()
    {
        return dataPoints;
    }

    public void setDataPoints(int dataPoints)
    {
        this.dataPoints = dataPoints;
    }

    public void setValues()
    {
        int roll;
        Dice rand  = new Dice(100);
        this.sides = rand.getSides();
        values = new int[dataPoints];
        for (int i = 0; i < dataPoints; i++)
        {
            roll = rand.roll();
            values[i] = roll;
        }
    }

    public void drawTable(int range)
    {
        this.range = range;
        setValues();

        for (int i = 1; i <= sides; i+=10)
        {
            StringBuilder str = new StringBuilder();
            for (int value: values)
            {
                if (value >= i && value <= i+9)
                {
                    str.append("*");
                }
            }
            if (i==1) System.out.println(i + " - " + (i+9) + "   | " + str);
            else if (i > 9 && i < 90) System.out.println(i + " - " + (i+9) + "  | " + str);
            else System.out.println(i + " - " + (i+9) + " | " + str);

        }
    }

    public int getRange()
    {
        return range;
    }

    public void setRange(int range)
    {
        this.range = range;
    }

    @Override
    public String toString()
    {
        return Arrays.toString(values);
    }
}
