import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.concurrent.TimeUnit;

import uk.ac.leedsbeckett.oop.LBUGraphics;

public class TurtleGraphics extends LBUGraphics
{
    private JFrame MainFrame;
    private JTextArea textArea;
    private JScrollPane scrollPane;
    private JButton button;
    private String commandList = "";
    private JPanel panel;

    private final String[] VALID_COMMANDS =
            {
                    "about", "black", "blue", "clear", "cyan", "gray", "green",  "magenta",
                    "left","load", "move", "orange", "pendown", "penup", "pink",
                    "red", "reset", "reverse", "right", "save", "white", "yellow"
            };

    private final String[] COLOURS =
            {
                    "black", "blue", "cyan", "gray", "green", "magenta", "orange",
                    "pink", "red", "white", "yellow"
            };




    public TurtleGraphics()
    {
        MainFrame = new JFrame();
        textArea = new JTextArea( 23, 15);
        panel = new JPanel(new BorderLayout());
        scrollPane = new JScrollPane(textArea);

        button = new JButton("Clear");
        button.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                textArea.setText("");
            }
        });

        panel.add(scrollPane, BorderLayout.NORTH);
        panel.add(button, BorderLayout.SOUTH);

        MainFrame.add(panel);
        MainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        MainFrame.setLayout(new FlowLayout());
        MainFrame.add(this);
        MainFrame.pack();
        MainFrame.setVisible(true);

    }

    private void doAboutCommand(String[] commands)
    {
        if (hasParameters(commands))
        {
            invalidCommandMessage("About command has 0 parameters");
        }
        else
        {
            addToCommandList(commands);
            about();
        }
    }

    private void doColourCommand(String[] commands)
    {

        if (hasParameters(commands))
        {
            invalidCommandMessage(commands[0] + "command has 0 parameters");
        }
        else
        {
            addToCommandList(commands);
            switch (commands[0])
            {
                case "black" -> setPenColour(Color.black);
                case "blue" -> setPenColour(Color.blue);
                case "cyan" -> setPenColour(Color.cyan);
                case "gray" -> setPenColour(Color.gray);
                case "green" -> setPenColour(Color.green);
                case "magenta" -> setPenColour(Color.magenta);
                case "orange" -> setPenColour(Color.orange);
                case "pink" -> setPenColour(Color.pink);
                case "red" -> setPenColour(Color.red);
                case "white" -> setPenColour(Color.white);
                case "yellow" -> setPenColour(Color.yellow);
                default -> invalidCommandMessage("Unknown colour: " + commands[0]);
            }
        }
    }

    private void doClearCommand(String[] commands)
    {
        if (hasParameters(commands))
        {
            invalidCommandMessage("Clear command has 0 parameters");
        }
        else
        {
            addToCommandList(commands);
            clear();
        }
    }

    private void doDrawOffCommand(String[] commands)
    {
        if (hasParameters(commands))
        {
            invalidCommandMessage("Penup command has 0 parameters");
        }
        else
        {
            addToCommandList(commands);
            drawOff();
        }
    }

    private void doDrawOnCommand(String[] commands)
    {
        if (hasParameters(commands))
        {
            invalidCommandMessage("Pendown command has 0 parameters");
        }
        else
        {
            addToCommandList(commands);
            drawOn();
        }
    }

    private void doForwardCommand(String[] commands)
    {
        if (!hasOneParameter(commands))
        {
            invalidCommandMessage("Move command must have 1 parameter");
            return;
        }
        int parameter = checkInt(commands[1]);
        if (parameter < 0)
        {
            invalidCommandMessage("Move parameter must be a positive integer");
        }
        else
            if (withinFrame(getDirection(), parameter))
            {
                addToCommandList(commands);
                forward(parameter);
            }
            else
            {
                invalidCommandMessage("The turtle cannot move outside the window");
            }
    }

    private void doLeftCommand(String[] commands)
    {
        if (!hasParameters(commands))
        {
            addToCommandList(commands);
            left();
        }
        else if (hasOneParameter(commands))
        {
            int parameter = checkInt(commands[1]);
            addToCommandList(commands);
            left(parameter);
        }
        else
        {
            invalidCommandMessage("Error loading file");
        }
    }

    private void doLoadCommand(String[] commands)
    {
        if (!hasParameters(commands))
        {
            try
            {
                String fileName = JOptionPane.showInputDialog("Please enter a file name");
                if (fileName.endsWith(".txt"))
                {
                    fileName = fileName.substring(0, fileName.length() - 4);
                }

                File file = new File(fileName + ".txt");
                FileReader fileReader = null;
                try
                {
                    fileReader = new FileReader(file);
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    String line;
                    while ((line = bufferedReader.readLine()) != null)
                    {
                        if (!line.equals("load") && !line.equals("save"))
                        {
                            processCommand(line);
                            TimeUnit.MILLISECONDS.sleep(500);
                        }

                    }

                    confirmationMessage(fileName + ".txt loaded successfully");
                    addToCommandList(commands);
                } catch (IOException e)
                {
                    invalidCommandMessage("Error loading file");
                } catch (InterruptedException e)
                {
                    throw new RuntimeException(e);
                }
            }
            catch(NullPointerException e)
            {
                confirmationMessage("Loading file cancelled");
            }
        }
        else
        {
            invalidCommandMessage("Load command has 0 parameters");
        }
    }

    private void doResetCommand(String[] commands)
    {
        if (hasParameters(commands))
        {
            invalidCommandMessage("Reset command has 0 parameters");
        }
        else
        {
            addToCommandList(commands);
            reset();
        }
    }

    private void doReverseCommand(String[] commands)
    {
        if (!hasOneParameter(commands))
        {
            invalidCommandMessage("Reverse command must have 1 parameter");
            return;
        }
        int parameter = checkInt(commands[1]);
        if (parameter < 0)
        {
            invalidCommandMessage("Reverse parameter must be a positive integer");
        }
        else
        {
            addToCommandList(commands);
            forward(parameter * -1);
        }
    }


    private void doRightCommand(String[] commands)
    {
        if (!hasParameters(commands))
        {
            addToCommandList(commands);
            right();
        }
        else if (hasOneParameter(commands))
        {
            int parameter = checkInt(commands[1]);
            addToCommandList(commands);
            right(parameter);
        }
        else
        {
            invalidCommandMessage("Right command can have a maximum of 1 parameter");
        }
    }

    private void doSaveCommand(String[] commands)
    {
        if (!hasParameters(commands))
        {
            try
            {
                String fileName = JOptionPane.showInputDialog("Please enter a file name");
                if (fileName.endsWith(".txt"))
                {
                    fileName = fileName.substring(0, fileName.length() - 4);
                }

                File f = new File(fileName + ".txt");
                if (f.exists())
                {
                    JOptionPane.showMessageDialog(null, "File already exists" ,
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try
                {
                    FileWriter file = new FileWriter(fileName + ".txt");
                    BufferedWriter bufferedWriter = new BufferedWriter(file);
                    bufferedWriter.write(commandList);
                    bufferedWriter.close();
                    confirmationMessage(fileName + ".txt saved successfully");
                    addToCommandList(commands);
                }

                catch (IOException e)
                {
                    invalidCommandMessage("Error saving file");
                }
            }

            catch(NullPointerException e)
            {
                confirmationMessage("File not saved");
            }
        }
        else
        {
            invalidCommandMessage("Save command has 0 parameters");
        }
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

    private boolean isInStringArray(String[] array, String checkValue)
    {
        boolean found = false;
        for (String s : array)
        {
            if (s.equals(checkValue))
            {
                found = true;
                break;
            }
        }
        return found;
    }

    public int checkInt(String parameter)
    {
        int parameterInt = 0;
        try
        {
            parameterInt = Integer.parseInt(parameter);
        }
        catch (NumberFormatException e)
        {
            invalidCommandMessage("Parameter must be a positive integer");
        }
        return parameterInt;
    }

    public boolean hasParameters(String[] commands)
    {
        return commands.length > 1;
    }

    public boolean hasOneParameter(String[] commands)
    {
        return commands.length == 2;
    }

    public boolean withinFrame(int direction, int distance)
    {
        int angle;
        int endX;
        int endY;
        if (direction >= 0 && direction <= 90)
        {
            angle = direction;
            endX = (int) (distance * Math.cos(Math.toRadians(angle))) + getxPos();
            endY = (int) -(distance * Math.sin(Math.toRadians(angle))) + getyPos();
        }
        else if (direction > 90 && direction <= 180)
        {
            angle = direction - 90;
            endX = (int) - (distance * Math.sin(Math.toRadians(angle))) + getxPos();
            endY = (int) - (distance * Math.cos(Math.toRadians(angle))) + getyPos();
        }
        else if ( direction > 180 && direction <= 270)
        {
            angle = direction;
            endX = (int)  -(distance * Math.cos(Math.toRadians(angle))) + getxPos();
            endY = (int) (distance * Math.sin(Math.toRadians(angle))) + getyPos();
        }
        else
        {
            angle = direction - 90;
            endX = (int) (distance * Math.sin(Math.toRadians(angle))) + getxPos();
            endY = (int) (distance * Math.cos(Math.toRadians(angle))) + getyPos();
        }

        if (endX > getWidth() || endX < 0 || endY > getHeight() || endY < 0)
            return false;
        else
            return true;


    }

    private void invalidCommandMessage(Object message)
    {
        JOptionPane.showMessageDialog(null, message ,
                "Invalid command", JOptionPane.ERROR_MESSAGE);
    }
    private void confirmationMessage(Object message)
    {
        JOptionPane.showMessageDialog(null, message);
    }

    private void addToCommandList(String[] commands)
    {
        String command = String.join(" ", commands);
        commandList += command + "\n";
        textArea.append(command + "\n");

    }


    @Override
    public void processCommand(String command)
    {
        String[] commands = command.split(" ");

        if (!isCommandValid(commands[0]))
        {
            invalidCommandMessage(commands[0] + " is not a valid command.");
        }
        else if (isInStringArray(COLOURS, commands[0]))
        {
            doColourCommand(commands);
            commandList += command + "\n";
        }
        else
        {
            switch (commands[0])
            {
                case "about" -> doAboutCommand(commands);
                case "clear" -> doClearCommand(commands);
                case "left" -> doLeftCommand(commands);
                case "load" -> doLoadCommand(commands);
                case "move" -> doForwardCommand(commands);
                case "pendown" -> doDrawOnCommand(commands);
                case "penup" -> doDrawOffCommand(commands);
                case "reset" -> doResetCommand(commands);
                case "reverse" -> doReverseCommand(commands);
                case "right" -> doRightCommand(commands);
                case "save" -> doSaveCommand(commands);
                default -> invalidCommandMessage(commands[0] + ": Not yet implemented");
            }

        }
    }

}
