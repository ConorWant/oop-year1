package week4;

import java.util.ArrayList;
import java.util.Scanner;

public class DiceDriver
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of sides for dice 1");
        int side1 = sc.nextInt();
        Dice dice1 = new Dice(side1);

        System.out.println("Enter the number of sides for dice 2");
        int side2 = sc.nextInt();
        Dice dice2 = new Dice(side2);

        int roll1;
        int roll2;
        ArrayList<Integer> roll_store1 = new ArrayList<>();
        ArrayList<Integer> roll_store2 = new ArrayList<>();

        for (int i = 0; i < 3; i++)
        {
            roll1 = dice1.roll();
            roll_store1.add(roll1);
            roll2 = dice2.roll();
            roll_store2.add(roll2);
            System.out.println("Dice 1 Roll " + (i + 1) + ": " + roll1);
            System.out.println("Dice 2 Roll " + (i + 1) + ": " + roll2);
        }
        int sum1 = dice1.sum(roll_store1);
        int sum2 = dice2.sum(roll_store2);
        float avg1 = dice1.avg(roll_store1);
        float avg2 = dice2.avg(roll_store2);

        System.out.println("Dice 1 rolled a total of " + sum1 + " and rolled " + avg1 + " on average.");
        System.out.println("Dice 2 rolled a total of " + sum2 + " and rolled " + avg2 + " on average.");
    }
}
