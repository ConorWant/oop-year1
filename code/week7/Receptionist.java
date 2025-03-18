package week7;

import java.util.Arrays;


public class Receptionist extends Employee
{
    private static final String[] RECEPTIONIST_SPECIALITIES = {"Records", "Queries", "Appointments"};

    public Receptionist()
    {
        super();
    }

    @Override
    public String getSpeciality()
    {
        return speciality;
    }

    @Override
    public void setSpeciality(String speciality)
    {
        if (Arrays.stream(RECEPTIONIST_SPECIALITIES).anyMatch(speciality::equals))
        {
            this.speciality = speciality;
        }
        else
        {
            System.out.println("Invalid receptionist speciality");
        }
    }

    @Override
    public String toString() {
        return "Cook " + super.toString() + ", specialises in " + speciality;
    }

}
