package lab.fileHandling;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class Driver
{
    private static final String[] IMAGE_EXTENSIONS = {"jpg", "jpeg", "png", "gif", "bmp"};
    private static final String[] TEXT_EXTENSIONS = {"txt"};

    public static void main(String[] args)
    {
        System.out.println("Please enter the name of the file: ");
        Scanner sc = new Scanner(System.in);
        String fileName = sc.nextLine();

        String extension = fileName.split("\\.")[1];
        sc.close();

        if (Arrays.stream(IMAGE_EXTENSIONS).anyMatch(extension::equals))
        {
            readImageFile(fileName);
        }
        else if (Arrays.stream(TEXT_EXTENSIONS).anyMatch(extension::equals))
        {
            readTextFile(fileName);
        }
        else
        {
            System.out.println("Unknown file extension");
        }
    }
    private static void readTextFile(String fileName)
    {
        System.out.println("Reading text file " + fileName);

        try
        {
            FileReader fileReader = new FileReader(fileName);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String line;
            while (true)
            {
                line = bufferedReader.readLine();
                if (line == null) break;
                System.out.println(line);
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void readImageFile(String fileName)
    {
        System.out.println("Reading image file " + fileName);
        BufferedImage img = null;
        try
        {
            img = ImageIO.read( new File("strawberry.jpg") );
            //img = new BufferedImage( 1, 1, BufferedImage.TYPE_INT_RGB );

            ImageIO.write(img, "jpg", new File("strawberry_new.jpg"));
        }
        catch (IOException e)
        {
        }

    }
}
