package week7.hospital;

import java.util.Arrays;
import java.util.Scanner;


public class Porter extends Employee
{
    private static final String[] PORTER_SPECIALITIES = {"transport", "communication", "maintenance"};

    public Porter()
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
        if (Arrays.stream(PORTER_SPECIALITIES).anyMatch(speciality.toLowerCase()::equals))
        {
            this.speciality = speciality;
        }
        else
        {
            System.out.println("Invalid porter speciality");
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
        return "Porter " + super.toString() + ", specialises in " + speciality;
    }
}
