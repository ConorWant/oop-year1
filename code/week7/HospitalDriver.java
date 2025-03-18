package week7;

import java.util.Scanner;

public class HospitalDriver
{
    public static void main(String[] args)
    {
        System.out.println("Hospital employee creator/n");
        Scanner sc = new Scanner(System.in);
        System.out.println("Which category of employee do you want to create?");
        String category = sc.nextLine();

        switch (category)
        {
            case "Doctor":
                Doctor doctor = new Doctor();
                doctor.createEmployee("Doctor");
                break;

            case "Nurse":
                Nurse nurse = new Nurse();
                nurse.createEmployee("Nurse");
                break;

            case "Cleaner":
                Cleaner cleaner = new Cleaner();
                cleaner.createEmployee("Cleaner");
                break;

            case "Porter":
                Porter porter = new Porter();
                porter.createEmployee("Porter");
                break;

            case "Cook":
                Cook cook = new Cook();
                cook.createEmployee("Cook");
                break;

            case "Receptionist":
                Receptionist receptionist = new Receptionist();
                receptionist.createEmployee("Receptionist");
                break;

            default:
                System.out.println("Invalid category");
                break;
        }



    }
}
