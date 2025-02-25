package hilogame;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Driver
{
    public static void main(String[] args)
    {
        HiLoGame game = new HiLoGame(4);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the maximum value for the guessing game: ");

        while (true)
        {
            try
            {
                int maxValue = scanner.nextInt();
                game.setChosenNumber(maxValue);
                break;
            }
            catch(InputMismatchException e)
            {
                scanner.next();
                System.out.println("Invalid Entry - Please enter the maximum value for the guessing game:");
            }
        }

        game.startGame();

        System.out.println(game.toString());


    }
}
