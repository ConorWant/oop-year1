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
        String personPlay;    //User's play -- "R", "P", or "S"
        String computerPlay = "";  //Computer's play -- "R", "P", or "S"
        int computerInt;      //Randomly generated number used to determine
                              //computer's play


        Scanner scan = new Scanner(System.in);
        Random generator = new Random();

        System.out.println("Enter R, P or S: ");
        personPlay = scan.nextLine();
        personPlay = personPlay.toUpperCase();

        computerInt = generator.nextInt(4);

        //Translate computer's randomly generated play to string
        switch (computerInt)
        {
        case 1:
            computerPlay = "R";
            break;
        case 2:
            computerPlay = "P";
            break;
        case 3:
            computerPlay = "S";
            break;
        }


        System.out.println(computerPlay);
        //See who won.  Use nested ifs instead of &&.
        if (personPlay.equals(computerPlay))
            System.out.println("It's a tie!");
        else if (personPlay.equals("R"))
            if (computerPlay.equals("S"))
                System.out.println("Rock crushes scissors.  You win!!");
            else
                System.out.println("test");


        //...  Fill in rest of code
    }
}