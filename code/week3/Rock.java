package week3;

// ****************************************************************
//   Rock.java
//
//   Play Rock, Paper, Scissors with the user
//
// ****************************************************************
import java.util.Scanner;
import java.util.Random;


public class Rock
{
    public static void main(String[] args)
    {
        String personPlay;
        String computerPlay = "";
        int computerInt;


        Scanner scan = new Scanner(System.in);
        Random generator = new Random();

        System.out.println("Enter Rock, Paper or Scissors: ");
        personPlay = scan.nextLine();

        if (personPlay.equalsIgnoreCase("R") || personPlay.equals("rock"))
            personPlay = "Rock";
        else if (personPlay.equalsIgnoreCase("P") || personPlay.equals("paper"))
            personPlay = "Paper";
        else if (personPlay.equalsIgnoreCase("S") || personPlay.equals("scissors"))
            personPlay = "Scissors";

        computerInt = generator.nextInt(3);
        switch (computerInt)
        {
        case 0:
            computerPlay = "Rock";
            break;
        case 1:
            computerPlay = "Paper";
            break;
        case 2:
            computerPlay = "Scissors";
            break;
        }
        System.out.println("Computer plays " + computerPlay);
        System.out.println();

        if (personPlay.equals(computerPlay))
            System.out.println("It's a tie!");
        else if (personPlay.equals("Rock"))
            if (computerPlay.equals("Scissors"))
                System.out.println("Rock crushes scissors.  You win!!");
            else
                System.out.println("Paper covers rock. You lose!!");

        else if (personPlay.equals("Paper"))
            if (computerPlay.equals("Rock"))
                System.out.println("Paper covers rock.  You win!!");
            else
                System.out.println("Scissors cut paper.  You lose!!");

        else if (personPlay.equals("Scissors"))
            if (computerPlay.equals("Paper"))
                System.out.println("Scissors cut paper.  You win!!");
            else
                System.out.println("Rock crushes scissors.  You lose!!");



    }
}