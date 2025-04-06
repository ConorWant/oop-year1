package week9.postcodes;

import week9.bankaccount.Account;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Postcode
{

    private String postcode;
    private String firstname;
    private String surname;
    private ArrayList<Postcode> postcodes = new ArrayList<>();

    public Postcode()
    {

    }
    public Postcode(String firstname, String surname, String postcode)
    {
        this.firstname = firstname;
        this.surname = surname;
        this.postcode = postcode;
    }
    public String getPostcode()
    {
        return postcode;
    }

    public void setPostcode(String postcode)
    {
        this.postcode = postcode;
    }

    public String getFirstname()
    {
        return firstname;
    }

    public void setFirstname(String firstname)
    {
        this.firstname = firstname;
    }

    public String getSurname()
    {
        return surname;
    }

    public void setSurname(String surname)
    {
        this.surname = surname;
    }

    public void readData(String filename)
    {
        try
        {
            FileReader fileReader = new FileReader(filename);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String line;
            String[] namesCodes;
            while (true)
            {
                line = bufferedReader.readLine();
                if (line == null) break;
                namesCodes= line.split("\\t");
                Postcode p = new Postcode(namesCodes[0], namesCodes[1], namesCodes[2]);
                postcodes.add(p);
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found: " + filename);
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }

    public void displayData()
    {
        System.out.println("Firstname   |  Surname   |  Postcode\n");
        for (Postcode p : postcodes)
        {
            System.out.format("%-13s%-10s%15s", p.getFirstname(), "  " + p.getSurname(), p.getPostcode() + "\n");
        }
    }

    @Override
    public String toString()
    {
        return getFirstname() + " " + getSurname() + " " + getPostcode();
    }
}
