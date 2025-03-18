package lab.inheritance;

import java.util.ArrayList;

public class ShapeDriver
{
    public static void main(String[] args)
    {
        Circle circle = new Circle(1);

        Rectangle rectangle = new Rectangle(2, 2);

        Ellipse ellipse = new Ellipse(3, 3);

        ArrayList<Shape> shapes = new ArrayList<Shape>();
        shapes.add(circle);
        shapes.add(rectangle);
        shapes.add(ellipse);

        for (Shape shape : shapes)
        {
            System.out.println(shape.toString());
        }
    }
}
