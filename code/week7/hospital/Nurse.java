package week7.hospital;

import java.util.Arrays;
import java.util.Scanner;


public class Nurse extends Employee
{
    private static final String[] NURSE_SPECIALITIES = {"practitioner", "obstetrics", "trauma", "midwife"};
    public Nurse()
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
        if (Arrays.stream(NURSE_SPECIALITIES).anyMatch(speciality.toLowerCase()::equals))
        {
            this.speciality = speciality;
        }
        else
        {
            System.out.println("Invalid nurse speciality");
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
        return "Nurse " + super.toString() + ", specialises in " + speciality;
    }
}
