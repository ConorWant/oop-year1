package lab.interfaces;

import lab.interfaces.items.Dice;
import lab.interfaces.shapes.Circle;
import lab.interfaces.shapes.Rectangle;
import lab.interfaces.shapes.Ellipse;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MyDrawingExample extends JFrame
{
    private final int XSIZE = 640;
    private final int YSIZE = 480;
    private ArrayList<MyDrawable> myDrawables = new ArrayList<>();

    public MyDrawingExample()
    {
        this.setSize(XSIZE, YSIZE);
        this.setVisible(true);

        Rectangle head = new Rectangle(640, 480);
        head.setLocation(new Point(0, 480));
        head.setColor(Color.red);
        myDrawables.add(head);

        Dice dice = new Dice();
        dice.setLocation(new Point(100, 100));
        myDrawables.add(dice);

        Circle left = new Circle(25);
        left.setLocation(new Point(200, 200));
        left.setColor(Color.cyan);
        myDrawables.add(left);

        Circle right = new Circle(25);
        right.setLocation(new Point(400, 200));
        right.setColor(Color.cyan);
        myDrawables.add(right);

        Ellipse mouth = new Ellipse(100, 50);
        mouth.setLocation(new Point(275, 300));
        myDrawables.add(mouth);

        this.getContentPane().addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent e)
            {
                dice.roll();
                if (dice.getNumber()==6) head.setColor(Color.yellow);
                else head.setColor(Color.red);
                paint(getGraphics());

            }
        });
    }

    @Override
    public void paint(Graphics g)
    {
        setBackground(Color.white);
        for(MyDrawable myDrawable : myDrawables)
        {
            myDrawable.paint(g);
        }
    }
}
