package week7;

import java.util.Arrays;


public class Cook extends Employee
{
    private static final String[] COOK_SPECIALITIES = {"Breakfast", "Lunch", "Dinner"};

    public Cook()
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
        if (Arrays.stream(COOK_SPECIALITIES).anyMatch(speciality::equals))
        {
            this.speciality = speciality;
        }
        else
        {
            System.out.println("Invalid cook speciality");
        }
    }

    @Override
    public String toString() {
        return "Cook " + super.toString() + ", specialises in " + speciality;
    }
}
