import javax.swing.*;
import java.awt.*;
import uk.ac.leedsbeckett.oop.LBUGraphics;

public class TurtleGraphics extends LBUGraphics
{

    private final String[] VALID_COMMANDS =
            {
                "about"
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

    private boolean isCommandValid(String command)
    {
        for (String validCommand : VALID_COMMANDS)
        {
            if (command.equals(validCommand))
                return true;
        }
        return false;
    }


    @Override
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
            case "about" -> about();
            case "penup" -> drawOff();
            case "pendown" -> drawOn();
            case "left" -> left();
            case "right" -> right();
            default -> displayMessage(commands[0] + ": Not yet implemented");
        }

    }


}
