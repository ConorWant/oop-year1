import javax.swing.*;
import java.awt.*;
import uk.ac.leedsbeckett.oop.LBUGraphics;

public class TurtleGraphics extends LBUGraphics
{
    public TurtleGraphics()
    {
        JFrame MainFrame = new JFrame();
        MainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        MainFrame.setLayout(new FlowLayout());
        MainFrame.add(this);
        MainFrame.pack();
        MainFrame.setVisible(true);
    }


    @Override
    public void processCommand(String command)
    {


        switch (command.toLowerCase())
        {
            case "about" -> about();
            case "penup" -> drawOff();
            case "pendown" -> drawOn();
            case "left" -> left();
            case "right" -> right();

        }

    }
}
