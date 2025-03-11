import javax.swing.*;
import java.awt.*;
import uk.ac.leedsbeckett.oop.LBUGraphics;

public class TurtleGraphics extends LBUGraphics
{

    private final String[] VALID_COMMANDS =
            {
                "about", "black", "clear", "green", "left", "move", "pendown", "penup",
                    "red", "reset","reverse", "right", "white",
            };

    public TurtleGraphics()
    {
        JFrame MainFrame = new JFrame();
        MainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        MainFrame.setLayout(new FlowLayout());
        MainFrame.add(this);
        MainFrame.pack();
        MainFrame.setVisible(true);
    }

    private void doAboutCommand(String[] commands)
    {
        if (commands.length > 1)
        {
            displayMessage("About command has 0 parameters");
        }
        else
            about();
    }

    private void doBlackCommand(String[] commands)
    {
        if (commands.length > 1)
        {
            displayMessage("Black command has 0 parameters");
        }
        else
            setPenColour(Color.black);
    }

    private void doForwardCommand(String[] commands)
    {
        if (commands.length != 2)
        {
            displayMessage("Move command must have 1 parameter");
        }
        else
            forward(commands[1]);
    }

    private void doDrawOnCommand(String[] commands)
    {
        if (commands.length > 1)
        {
            displayMessage("Pendown command has 0 parameters");
        }
        else
            drawOn();
    }

    private void doWhiteCommand(String[] commands)
    {
        if (commands.length > 1)
        {
            displayMessage("White command has 0 parameters");
        }
        else
            setPenColour(Color.white);
    }
    private boolean isCommandValid(String command)
    {
        for (String validCommand : VALID_COMMANDS)
        {
            if (command.equals(validCommand))
                return true;
        }
        return false;
    }


    public void processCommand(String command)
    {
        String[] commands = command.split(" ");

        if (!isCommandValid(commands[0]))
        {
            displayMessage(commands[0] + " is not a valid command.");
            return;
        }

        switch (commands[0])
        {
            case "about" -> doAboutCommand(commands);
            case "black" -> doBlackCommand(commands);
            /*case "clear" ->;
            case "green" ->;
            case "left" ->;*/
            case "move" -> doForwardCommand(commands);
            case "pendown" -> doDrawOnCommand(commands);
            /*case "penup" ->;
            case "red" ->;
            case "reset" ->;
            case "reverse" ->;
            case "right" ->;*/
            case "white" -> doWhiteCommand(commands);
            default -> displayMessage(commands[0] + ": Not yet implemented");
        }

    }

}
