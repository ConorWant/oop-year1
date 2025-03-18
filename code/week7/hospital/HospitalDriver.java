package week7.hospital;

import java.util.ArrayList;
import java.util.Scanner;

public class HospitalDriver
{
    static ArrayList<Employee> employees = new ArrayList<>();

    public static void main(String[] args)
    {
        System.out.println("Hospital employee creator");
        Scanner sc = new Scanner(System.in);

        boolean done = true;
        while(done)
        {
            System.out.println("Which category of employee do you want to create? (q to quit)");
            String category = sc.nextLine();
            category = category.toLowerCase();
            switch (category)
            {
                case "doctor":
                    Doctor doctor = new Doctor();
                    doctor.createEmployee();
                    employees.add(doctor);
                    break;

                case "nurse":
                    Nurse nurse = new Nurse();
                    nurse.createEmployee();
                    employees.add(nurse);
                    break;

                case "cleaner":
                    Cleaner cleaner = new Cleaner();
                    cleaner.createEmployee();
                    employees.add(cleaner);
                    break;

                case "porter":
                    Porter porter = new Porter();
                    porter.createEmployee();
                    employees.add(porter);
                    break;

                case "cook":
                    Cook cook = new Cook();
                    cook.createEmployee();
                    employees.add(cook);
                    break;

                case "receptionist":
                    Receptionist receptionist = new Receptionist();
                    receptionist.createEmployee();
                    employees.add(receptionist);
                    break;

                case "q":
                    for (Employee employee : employees)
                    {
                        System.out.println(employee);
                    }
                    done = false;
                    break;

                default:
                    System.out.println("Invalid category");
                    break;
            }

        }
    }
}
