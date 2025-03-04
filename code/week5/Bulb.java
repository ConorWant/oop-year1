package week5;

import java.util.Scanner;

public class Bulb
{
    Scanner sc = new Scanner(System.in);
    private String location;
    private boolean bulbStatus;
    private int brightness;
    private String colour;

    public Bulb()
    {
    }

    public void setLocation()
    {
        System.out.println("Please enter bulb location");
        this.location = sc.nextLine();
    }
    public String getLocation()
    {
        return location;
    }

    public void bulbOn()
    {
        this.bulbStatus = true;
    }

    public void bulbOff()
    {
        this.bulbStatus = false;
    }

    public String getBulbStatus()
    {
        if (bulbStatus)
        {
            return "On";
        }
        else
        {
            return "Off";
        }
    }

    public int getBrightness()
    {
        return brightness;
    }

    public void setBrightness()
    {
        System.out.println("Enter your desired brightness");
        this.brightness = sc.nextInt();
        sc.nextLine();
    }

    public String getColour()
    {
        return colour;
    }

    public void setColour()
    {
        System.out.println("Enter your desired colour");
        this.colour = sc.nextLine();
    }

    @Override
    public String toString()
    {
        return  getLocation() + "\t\t" + getBrightness() + "\t\t\t" + getColour() + "\t" + getBulbStatus();

    }

}
