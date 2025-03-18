package week7;

import java.util.Arrays;
import java.util.Scanner;

public class Cleaner extends Employee
{
    private static final String[] CLEANER_SPECIALITIES = {"Wards", "Toilets", "Equipment", "Hallways"};

    public Cleaner()
    {
    }

    @Override
    public String getSpeciality()
    {
        return speciality;
    }

    @Override
    public void setSpeciality(String speciality)
    {
        if (Arrays.stream(CLEANER_SPECIALITIES).anyMatch(speciality::equals))
        {
            this.speciality = speciality;
        }
        else
        {
            System.out.println("Invalid cleaner speciality");
        }
    }

    @Override
    public String toString() {
        return "Cleaner " + super.toString() + ", specialises in " + speciality;
    }
}
