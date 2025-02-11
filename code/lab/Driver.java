package lab;

public class Driver
{
    public static void main(String[] args)
    {
        System.out.println("Dice: Learning OOP example");

        //Dice dice1 = new Dice();
        Dice dice2 = new Dice(20);

        for (int i=0; i<20000; i++)
        {
            //dice1.roll();
            dice2.roll();
        }

        //dice1.showHistory();
        dice2.showHistory();
    }
}
