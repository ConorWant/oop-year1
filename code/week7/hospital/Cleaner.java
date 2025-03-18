package week7.hospital;

import java.util.Arrays;
import java.util.Scanner;

public class Cleaner extends Employee
{
    private static final String[] CLEANER_SPECIALITIES = {"wards", "toilets", "equipment", "hallways"};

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
        if (Arrays.stream(CLEANER_SPECIALITIES).anyMatch(speciality.toLowerCase()::equals))
        {
            this.speciality = speciality;
        }
        else
        {
            System.out.println("Invalid cleaner speciality");
        }
    }

    @Override
    public void createEmployee()
    {
        super.createEmployee();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter speciality: ");
        speciality = sc.nextLine();
        setSpeciality(speciality);
    }

    @Override
    public String toString() {
        return "Cleaner " + super.toString() + ", specialises in " + speciality;
    }
}
