package week9.postcodes;

import java.io.File;

public class PostcodeDriver
{
    public static void main(String[] args)
    {
        Postcode p = new Postcode();
        p.readData("postcodedata.txt");
        p.displayData();

    }
}
