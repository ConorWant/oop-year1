package lab;
import java.util.ArrayList;

public class Dice
{
    private int current_number;
    private int sides;
    private ArrayList<Integer> history = new ArrayList<>();

    public Dice()
    {
        this.sides = 6;
    }

    public Dice(int sides)
    {
        this.sides = sides;
    }


    public void roll()
    {
        this.current_number = (int)(Math.random() * this.sides) + 1;
        history.add(this.current_number);
    }

    public int get_Current_Number()
    {
        return this.current_number;
    }

    public void showHistory()
    {
        int[] counter = new int[this.sides];
        for (int i = 0; i < this.history.size(); i++)
        {
            counter[history.get(i) -1]++;
        }
        for (int i = 0; i < this.sides; i++)
        {
            System.out.println("Number of " + (i+1) + " " + counter[i]);
        }
    }
}
