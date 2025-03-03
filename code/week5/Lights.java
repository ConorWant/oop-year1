package week5;

import java.util.ArrayList;
import java.util.Scanner;

public class Lights
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<Bulb> bulbs = new ArrayList<>();
        boolean go = true;

        while (go)
        {
            System.out.println("Enter a number to choose an option:\n" +
                    "1: Add a new bulb\n" +
                    "2: Turn a bulb on\n" +
                    "3: Turn a bulb off\n" +
                    "4: Check status of all bulbs\n" +
                    "5: Quit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice)
            {
                case 1:
                    Bulb bulb = new Bulb();
                    bulb.setLocation();
                    bulb.setBrightness();
                    bulb.setColour();
                    bulbs.add(bulb);
                    break;
                case 2:
                    System.out.println("Which bulb would you like to turn on?");
                    int onBulb = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < bulbs.size(); i++)
                    {
                        if (onBulb - 1 == i)
                        {
                            bulbs.get(i).bulbOn();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Which bulb would you like to turn off?");
                    int offBulb = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < bulbs.size(); i++)
                    {
                        if (offBulb - 1 == i)
                        {
                            bulbs.get(i).bulbOff();
                        }
                    }
                    break;

                case 4:
                    for (int i = 0; i < bulbs.size(); i++)
                    {
                    System.out.println("Bulb " + (i + 1) + ": " + bulbs.get(i).toString());
                    }
                    break;
                case 5:
                    go = false;
                    break;
            }
        }
    }
}
