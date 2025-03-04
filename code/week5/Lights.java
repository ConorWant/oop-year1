package week5;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Lights
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<Bulb> bulbs = new ArrayList<>();
        boolean go = true;

        System.out.println("-----------------------------------------");
        System.out.println(" Welcome to the your lightbulb controls!");
        System.out.println("-----------------------------------------\n");

        while (go)
        {
            System.out.println("Enter a number to choose an option:\n" +
                    "1: Add a new bulb\n" +
                    "2: Turn a bulb on\n" +
                    "3: Turn a bulb off\n" +
                    "4: Check status of all bulbs\n" +
                    "5: Quit");
            try
            {
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice >= 1 && choice <= 5)
                {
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
                            System.out.println("Bulb\tColour\t\tBrightness\tColour\tStatus");
                            for (int i = 0; i < bulbs.size(); i++)
                            {
                                System.out.println("Bulb " + (i + 1) + "\t" + bulbs.get(i).toString());
                            }
                            break;
                        case 5:
                            go = false;
                            break;
                    }
                }
            }
            catch (InputMismatchException e)
            {
                System.out.println("Please enter a number between 1 and 5");
                sc.next();
            }
        }
    }
}
