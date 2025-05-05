import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Arrays;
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
    private JMenuBar menuBar;

    private final String[] VALID_COMMANDS =
            {
                    "about", "black", "blue", "clear", "cyan", "gray", "green",  "magenta",
                    "left","load", "move", "orange", "pencolour", "pendown", "penup", "penwidth", "pink",
                    "red", "reset", "reverse", "right", "save", "square","triangle", "white", "yellow"
            };

    private final String[] COLOURS =
            {
                    "black", "blue", "cyan", "gray", "green", "magenta", "orange",
                    "pink", "red", "white", "yellow"
            };

    private static final String[] IMAGE_EXTENSIONS = {"jpg", "jpeg", "png", "gif", "bmp"};
    private static final String[] TEXT_EXTENSIONS = {"txt"};




    public TurtleGraphics()
    {
        MainFrame = new JFrame();
        textArea = new JTextArea( 23, 15);
        textArea.setEditable(false);
        panel = new JPanel(new BorderLayout());
        scrollPane = new JScrollPane(textArea);

        button = new JButton("Clear");
        button.addActionListener(e -> doClearCommand(new String[]{"clear"}));

        panel.add(scrollPane, BorderLayout.NORTH);
        panel.add(button, BorderLayout.SOUTH);

        menuBar();
        MainFrame.add(panel);
        saveOnExit(MainFrame);
        MainFrame.setLayout(new FlowLayout());
        MainFrame.add(this);
        MainFrame.pack();
        MainFrame.setVisible(true);

    }

    private void menuBar()
    {
        menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem save = new JMenuItem("Save");
        save.addActionListener(e -> doSaveCommand(new String[]{"save"}));
        JMenuItem load = new JMenuItem("Load");
        load.addActionListener(e -> doLoadCommand(new String[]{"load"}));
        JMenuItem reset = new JMenuItem("Reset");
        reset.addActionListener(e -> doResetCommand(new String[]{"reset"}));
        JMenuItem clear = new JMenuItem("Clear");
        clear.addActionListener(e -> doClearCommand(new String[]{"clear"}));
        JMenuItem about = new JMenuItem("About");
        about.addActionListener(e -> doAboutCommand(new String[]{"about"}));
        fileMenu.add(save);
        fileMenu.add(load);
        fileMenu.add(reset);
        fileMenu.add(clear);
        fileMenu.addSeparator();
        fileMenu.add(about);

        JMenu commandsMenu = new JMenu("Commands");

        JMenu coloursMenu = new JMenu("Pen Colours");
        JMenuItem black = new JMenuItem("Black");
        JMenuItem blue = new JMenuItem("Blue");
        JMenuItem cyan = new JMenuItem("Cyan");
        JMenuItem gray = new JMenuItem("Gray");
        JMenuItem green = new JMenuItem("Green");
        JMenuItem magenta = new JMenuItem("Magenta");
        JMenuItem orange = new JMenuItem("Orange");
        JMenuItem pink = new JMenuItem("Pink");
        JMenuItem red = new JMenuItem("Red");
        JMenuItem white = new JMenuItem("White");
        JMenuItem yellow = new JMenuItem("Yellow");
        JMenuItem customColour = new JMenuItem("Custom Colour");
        coloursMenu.add(black);
        black.addActionListener(e -> doColourCommand(new String[]{"black"}));
        coloursMenu.add(blue);
        blue.addActionListener(e -> doColourCommand(new String[]{"blue"}));
        coloursMenu.add(cyan);
        cyan.addActionListener(e -> doColourCommand(new String[]{"cyan"}));
        coloursMenu.add(gray);
        gray.addActionListener(e -> doColourCommand(new String[]{"gray"}));
        coloursMenu.add(green);
        green.addActionListener(e -> doColourCommand(new String[]{"green"}));
        coloursMenu.add(magenta);
        magenta.addActionListener(e -> doColourCommand(new String[]{"magenta"}));
        coloursMenu.add(orange);
        orange.addActionListener(e -> doColourCommand(new String[]{"orange"}));
        coloursMenu.add(pink);
        pink.addActionListener(e -> doColourCommand(new String[]{"pink"}));
        coloursMenu.add(red);
        red.addActionListener(e -> doColourCommand(new String[]{"red"}));
        coloursMenu.add(white);
        white.addActionListener(e -> doColourCommand(new String[]{"white"}));
        coloursMenu.add(yellow);
        yellow.addActionListener(e -> doColourCommand(new String[]{"yellow"}));
        coloursMenu.add(customColour);
        customColour.addActionListener(e -> doPenColourCommand(combineStringArrays(
                new String[] {"pencolour"}, takeThreeParameters("Enter RGB values of custom colour"))));

        JMenuItem penwidth = new JMenuItem("Pen Width");
        JMenuItem penup = new JMenuItem("Pen Up");
        JMenuItem pendown = new JMenuItem("Pen Down");
        commandsMenu.add(penwidth);
        penwidth.addActionListener(e -> doPenWidthCommand(
                new String[]{"penwidth", takeOneParameter("Enter new pen width")}));
        commandsMenu.add(penup);
        penup.addActionListener(e -> doDrawOffCommand(new String[]{"penup"}));
        commandsMenu.add(pendown);
        pendown.addActionListener(e -> doDrawOnCommand(new String[]{"pendown"}));

        JMenu movementMenu = new JMenu("Movement");
        JMenuItem move = new JMenuItem("Move");
        move.addActionListener(e -> doForwardCommand(
                new String[]{"move", takeOneParameter("Enter move distance")}));
        JMenuItem reverse = new JMenuItem("Reverse");
        reverse.addActionListener(e -> doReverseCommand(
                new String[]{"reverse", takeOneParameter("Enter reverse distance")}));
        JMenuItem left = new JMenuItem("Left");
        left.addActionListener(e -> doLeftCommand(
                new String[]{"left", takeOneParameter("Enter angle to turn")}));
        JMenuItem right = new JMenuItem("Right");
        right.addActionListener(e -> doRightCommand
                (new String[]{"right", takeOneParameter("Enter angle to turn")}));
        movementMenu.add(move);
        movementMenu.add(reverse);
        movementMenu.add(left);
        movementMenu.add(right);

        JMenu shapesMenu = new JMenu("Shapes");
        JMenuItem square = new JMenuItem("Square");
        square.addActionListener(e -> doSquareCommand(
                new String[]{"square", takeOneParameter("Enter length of sides")}));
        JMenuItem equilateralTriangle = new JMenuItem("Equilateral Triangle");
        equilateralTriangle.addActionListener(e -> doTriangleCommand(
                new String[] {"triangle", takeOneParameter("Enter length of side")}));
        JMenuItem otherTriangles = new JMenuItem("Triangle");
        otherTriangles.addActionListener(e -> doTriangleCommand(
                combineStringArrays(new String[] {"triangle"}, takeThreeParameters("Enter length of side"))));
        shapesMenu.add(square);
        shapesMenu.add(equilateralTriangle);
        shapesMenu.add(otherTriangles);

        commandsMenu.add(coloursMenu);
        commandsMenu.add(movementMenu);
        commandsMenu.add(shapesMenu);

        menuBar.add(fileMenu);
        menuBar.add(commandsMenu);
        commandsMenu.add(coloursMenu);

        MainFrame.setJMenuBar(menuBar);
    }

    private void addToCommandList(String[] commands)
    {
        String command = String.join(" ", commands);
        commandList += command + "\n";
        textArea.append(command + "\n");
    }

    private int checkInt(String parameter)
    {
        int parameterInt = 0;
        try
        {
            parameterInt = Integer.parseInt(parameter);
            if (parameterInt < 0)
            {
                invalidCommandMessage("Parameter must be a positive integer");
            }
            else
                return parameterInt;

        }
        catch (IllegalArgumentException e)
        {
            invalidCommandMessage("Parameter must be a positive integer");
        }
        return parameterInt;
    }

    private boolean checkRGBValue(int parameter)
    {

        if (parameter < 0 || parameter > 255)
        {
            invalidCommandMessage("Parameter must be a positive integer between 0 and 255");
            return false;
        }
        else
            return true;

    }

    private static String[] combineStringArrays(String[] array1, String[] array2)
    {
        String[] combined = new String[array1.length + array2.length];
        System.arraycopy(array1, 0, combined, 0, array1.length);
        System.arraycopy(array2, 0, combined, array1.length, array2.length);
        return combined;
    }

    private void confirmationMessage(Object message)
    {
        JOptionPane.showMessageDialog(null, message);
    }

    private boolean fileExists(String fileName)
    {
        File f = new File(fileName);
        if (f.exists())
        {
            JOptionPane.showMessageDialog(null, "File already exists",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return true;
        }
        else
            return false;
    }

    private void drawLine(String[] commands, int startX, int startY, boolean startPenState, int parameter)
    {
        drawOff();
        setTurtleSpeed(0);
        forward(parameter);
        if (getyPos() > 0 && getyPos() < getHeight() && getxPos() > 0 && getxPos() < getWidth())
        {
            setTurtleSpeed(3);
            setPenState(startPenState);
            setxPos(startX);
            setyPos(startY);
            forward(0);
            forward(parameter);
            addToCommandList(commands);
        } else
        {
            setTurtleSpeed(1);
            setPenState(startPenState);
            setxPos(startX);
            setyPos(startY);
            forward(0);
            invalidCommandMessage("The turtle cannot move outside the window");
        }
    }

    private boolean hasOneParameter(String[] commands)
    {
        return commands.length == 2;
    }

    private boolean hasParameters(String[] commands)
    {
        return commands.length > 1;
    }

    private boolean hasThreeParameters(String[] commands)
    {
        return commands.length == 4;
    }

    private void invalidCommandMessage(Object message)
    {
        JOptionPane.showMessageDialog(null, message ,
                "Invalid command", JOptionPane.ERROR_MESSAGE);
    }

    private boolean isInStringArray(String[] array, String checkValue)
    {
        String checkValueLower = checkValue.toLowerCase();
        boolean found = false;
        for (String s : array)
        {
            if (s.equals(checkValueLower))
            {
                found = true;
                break;
            }
        }
        return found;
    }

    private void saveOnExit(JFrame frame)
    {
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter()
        {
            @Override
            public void windowClosing(WindowEvent e)
            {
                if (!commandList.endsWith("save\n"))
                {
                    if (doSaveCommand(new String[]{"save"}) == 2)
                    {
                        return;
                    }
                    else
                    {
                        frame.dispose();
                    }
                }
                else
                {
                    frame.dispose();
                }
            }
        });

    }

    private String takeOneParameter(String message)
    {
        return JOptionPane.showInputDialog(message);
    }

    private String[] takeThreeParameters(String message)
    {
        String parameters = JOptionPane.showInputDialog(message);
        return parameters.split(" ");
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

    private void doClearCommand(String[] commands)
    {
        if (hasParameters(commands))
        {
            invalidCommandMessage("Clear command has 0 parameters");
        }
        else
        {
            if (!commandList.endsWith("save\n"))
            {
                int choice = JOptionPane.showConfirmDialog(null,
                        "File not saved\n Would you like to save the file?",
                        "Unsaved File", JOptionPane.YES_NO_CANCEL_OPTION);
                switch (choice)
                {
                    case 0:
                    {
                        doSaveCommand(new String[]{"save"});
                        clear();
                        textArea.setText("");
                        commandList = "";
                        break;
                    }
                    case 1:
                    {
                        clear();
                        textArea.setText("");
                        commandList = "";
                        break;
                    }
                }
            }
            else
            {
                clear();
                textArea.setText("");
            }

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
        int startX = getxPos();
        int startY = getyPos();
        boolean startPenState = getPenState();

        if (!hasOneParameter(commands))
        {
            invalidCommandMessage("Move command must have 1 parameter");
            return;
        }
        int parameter = checkInt(commands[1]);
        if (parameter > 0)
        {
            drawLine(commands, startX, startY, startPenState, parameter);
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
            invalidCommandMessage("Left command can have a maximum of 1 parameter");
        }
    }

    private void doLoadCommand(String[] commands)
    {
        if (!hasParameters(commands))
        {
            String[] options = {"Image", "List of commands", "Cancel"};
            String fileType;
            int choice = JOptionPane.showOptionDialog(
                    null,
                    "Would you like to load an image or execute a list of commands?",
                    "Load Options",
                    JOptionPane.YES_NO_CANCEL_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[2]);

            switch (choice)
            {
                case 0:
                    fileType = ".png";
                    break;
                case 1:
                    fileType = ".txt";
                    break;
                default:
                    return;
            }
            try
            {
                String fileName = JOptionPane.showInputDialog("Please enter a file name");
                fileName += fileType;
                String extension = fileName.split("\\.")[1];
                if (Arrays.stream(TEXT_EXTENSIONS).anyMatch(extension::equals))
                {

                    FileReader fileReader;
                    try
                    {
                        fileReader = new FileReader(fileName);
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

                        confirmationMessage(fileName + " loaded successfully");
                        addToCommandList(commands);
                    } catch (IOException e)
                    {
                        invalidCommandMessage("Error loading file");
                    } catch (InterruptedException e)
                    {
                        throw new RuntimeException(e);
                    }
                }
                else if (Arrays.stream(IMAGE_EXTENSIONS).anyMatch(extension::equals))
                {

                    try
                    {
                        BufferedImage img = ImageIO.read(new File(fileName));
                        setBufferedImage(img);
                        confirmationMessage(fileName + " loaded successfully");
                    } catch (IOException e)
                    {
                        invalidCommandMessage("Error loading file");
                    }
                }
            }
            catch(NullPointerException e)
                {
                    confirmationMessage("Loading file cancelled");
                }
            catch (ArrayIndexOutOfBoundsException e)
            {
                invalidCommandMessage("Error loading file");
            }

        }
        else
        {
            invalidCommandMessage("Load command has 0 parameters");
        }
    }

    private void doPenColourCommand(String[] commands)
    {
        if (hasThreeParameters(commands))
        {
            int parameter1 = checkInt(commands[1]);
            int parameter2 = checkInt(commands[2]);
            int parameter3 = checkInt(commands[3]);

            if (checkRGBValue(parameter1) && checkRGBValue(parameter2) && checkRGBValue(parameter3))
            {
                addToCommandList(commands);
                penColour(parameter1, parameter2, parameter3);
            }
        }
        else
        {
            invalidCommandMessage("PenColour command must have 3 parameters");
        }
    }

    private void doPenWidthCommand(String[] commands)
    {
        if (hasOneParameter(commands))
        {
            int parameter = checkInt(commands[1]);
            addToCommandList(commands);
            penWidth(parameter);
        }
        else
        {
            invalidCommandMessage("PenWidth command must have 1 parameter");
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
        int startX = getxPos();
        int startY = getyPos();
        boolean startPenState = getPenState();

        if (!hasOneParameter(commands))
        {
            invalidCommandMessage("Move command must have 1 parameter");
            return;
        }
        int parameter = checkInt(commands[1]);
        if (parameter > 0)
        {
            parameter = parameter * -1;
            drawLine(commands, startX, startY, startPenState, parameter);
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

    private int doSaveCommand(String[] commands)
    {
        if (!hasParameters(commands))
        {
            String[] options = {"Image", "List of commands", "Cancel", "Exit without saving"};
            String fileType = "";
            int choice = JOptionPane.showOptionDialog(
                    null,
                    "Would you like to save your image or a list of commands?",
                    "Save Options",
                    JOptionPane.YES_NO_CANCEL_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[2]);

            switch (choice)
            {
                case 0:
                    fileType = ".png";
                    break;
                case 1:
                    fileType = ".txt";
                    break;
                case 3:
                    System.exit(0);
                    break;
                default:
                    return 2;
            }
            try
            {
                String fileName = JOptionPane.showInputDialog("Please enter a file name");
                fileName += fileType;
                String extension = fileName.split("\\.")[1];
                if (Arrays.stream(TEXT_EXTENSIONS).anyMatch(extension::equals))
                {
                    if (fileExists(fileName)) return 2;

                    try
                    {
                        FileWriter file = new FileWriter(fileName);
                        BufferedWriter bufferedWriter = new BufferedWriter(file);
                        bufferedWriter.write(commandList);
                        bufferedWriter.close();
                        confirmationMessage(fileName + " saved successfully");
                        addToCommandList(commands);
                        return 0;
                    } catch (IOException e)
                    {
                        invalidCommandMessage("Error saving file");
                    }
                }

                else if (Arrays.stream(IMAGE_EXTENSIONS).anyMatch(extension::equals))
                {
                    BufferedImage bufferedImage = getBufferedImage();
                    if(fileExists(fileName)) return 2;

                    try
                    {
                        ImageIO.write(bufferedImage, "png", new File(fileName));
                        confirmationMessage(fileName + " saved successfully");
                        addToCommandList(commands);
                        return 1;
                    }
                    catch(IOException e)
                    {
                        invalidCommandMessage("Error saving file");
                    }

                }
                else
                {
                    invalidCommandMessage("File extension not supported");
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
        return 2;
    }

    private void doSquareCommand(String[] commands)
    {
        if (!hasOneParameter(commands))
        {
            invalidCommandMessage("Square command must have 1 parameter");
            return;
        }
        int parameter = checkInt(commands[1]);
        if (parameter >0)
        {
            addToCommandList(commands);
            square(parameter);
        }
    }

    private void doTriangleCommand(String[] commands)
    {
        if (hasOneParameter(commands))
        {
            int parameter = checkInt(commands[1]);
            triangle(parameter);
            addToCommandList(commands);
        }
        else if (hasThreeParameters(commands))
        {
            int parameter1 = checkInt(commands[1]);
            int parameter2 = checkInt(commands[2]);
            int parameter3 = checkInt(commands[3]);

            if (parameter1 + parameter2 > parameter3 && parameter1 + parameter3 > parameter2
                    && parameter2 + parameter3 > parameter1)
            {
                triangle(parameter1, parameter2, parameter3);
                addToCommandList(commands);
            }
            else
                invalidCommandMessage("This triangle cannot exist\nThe sum of any two " +
                        "sides of a triangle must be greater than the third side." );
        }
        else
        {
            invalidCommandMessage("Triangle command must have either 1 or 3 parameters");
        }

    }

    private void penColour(int red, int green, int blue)
    {
        Color color = new Color(red, green, blue);
        setPenColour(color);
    }

    private void penWidth(int width)
    {
        setStroke(width);
    }

    protected void square(int sideLength)
    {
        int startDirection = getDirection();

        drawOn();
        forward(sideLength);
        right();
        forward(sideLength);
        right();
        forward(sideLength);
        right();
        forward(sideLength);
        drawOff();
        pointTurtle(startDirection + 90);
    }

    protected void triangle(int sideLength)
    {
        drawOn();
        forward(sideLength);
        left(120);
        forward(sideLength);
        left(120);
        forward(sideLength);
        left(120);
        drawOff();
    }

    protected void triangle(int sideLengthA, int sideLengthB, int sideLengthC)
    {
        double angleA = Math.toDegrees(Math.acos((sideLengthB * sideLengthB
                + sideLengthC * sideLengthC - sideLengthA * sideLengthA) / (2.0 * sideLengthB * sideLengthC)));
        double angleB = Math.toDegrees(Math.acos((sideLengthA * sideLengthA
                + sideLengthC * sideLengthC - sideLengthB * sideLengthB) / (2.0 * sideLengthA * sideLengthC)));
        double angleC = Math.toDegrees(Math.acos((sideLengthA * sideLengthA
                + sideLengthB * sideLengthB - sideLengthC * sideLengthC) / (2.0 * sideLengthA * sideLengthB)));

        drawOn();
        forward(sideLengthA);
        left(180 - (int) angleC);
        forward(sideLengthB);
        left(180 - (int) angleA);
        forward(sideLengthC);
        left(180 - (int) angleB);
        drawOff();

    }


    @Override
    public void about()
    {
        super.about();
        JLabel name = new JLabel("Conor Barron");
        name.setForeground(Color.red);
        name.setFont(new Font("Arial", Font.BOLD, 20));
        name.setBounds(750, 300, 200, 100);
        name.setLayout(null);
        MainFrame.add(name);
        MainFrame.setComponentZOrder(name, 0);
        MainFrame.repaint();

    }

    @Override
    public void processCommand(String command)
    {
        String[] commands = command.split(" ");

        if (!isInStringArray(VALID_COMMANDS, commands[0]))
        {
            invalidCommandMessage(commands[0] + " is not a valid command.");
        }
        else if (isInStringArray(COLOURS, commands[0]))
        {
            doColourCommand(commands);
        }
        else
        {
            switch (commands[0].toLowerCase())
            {
                case "about" -> doAboutCommand(commands);
                case "clear" -> doClearCommand(commands);
                case "left" -> doLeftCommand(commands);
                case "load" -> doLoadCommand(commands);
                case "move" -> doForwardCommand(commands);
                case "pencolour" -> doPenColourCommand(commands);
                case "pendown" -> doDrawOnCommand(commands);
                case "penup" -> doDrawOffCommand(commands);
                case "penwidth"-> doPenWidthCommand(commands);
                case "reset" -> doResetCommand(commands);
                case "reverse" -> doReverseCommand(commands);
                case "right" -> doRightCommand(commands);
                case "save" -> doSaveCommand(commands);
                case "square" -> doSquareCommand(commands);
                case "triangle" -> doTriangleCommand(commands);
                default -> invalidCommandMessage(commands[0] + ": Not yet implemented");
            }

        }
    }

    @Override
    public void reset()
    {
        super.reset();
        this.setPenColour(Color.red);
    }


}
