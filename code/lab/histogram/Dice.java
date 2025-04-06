package lab.histogram;
import java.util.ArrayList;

public class Dice implements Histogram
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

    @Override
    public void histogram(int steps)
    {
        ArrayList<Integer> data = new ArrayList<>();
        for (int i = 0; i < 150; i++)
        {
            this.roll();
            data.add(this.current_number);
        }

        int columns = this.sides/steps;
        int start = 1;
        int end = start + (steps - 1);

        for (int i = start; i < columns; i++)
        {
            int length = data.size();
            int finalEnd = end;
            data.removeIf(n -> n <= finalEnd);
            int newLength = data.size();
            int items = length - newLength;
            String asterixes = "*".repeat(items);
            String str = "%d - %d: \t| %s (%d)".formatted(start, end, asterixes, items);
            System.out.println(str);
            start += steps;
            end += steps;
        }

        if (this.sides % steps != 0)
        {
            int length = data.size();
            int finalEnd = end;
            data.removeIf(n -> n <= finalEnd);
            int newLength = data.size();
            int items = length - newLength;
            String asterixes = "*".repeat(items);
            String str = "%d - %d: \t| %s (%d)\n".formatted(start, end, asterixes, items);
            System.out.println(str);
        }
    }
}
