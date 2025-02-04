package lab;

import java.util.Scanner;

public class PasswordChecker {

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("Password checker");
        System.out.println("============================================");
        System.out.println("This program will check the password against the following rules");
        System.out.println("\t-- minimum 8 characters long");
        System.out.println("\t-- minimum 1 lowercase letter");
        System.out.println("\t-- minimum 1 uppercase letter");
        System.out.println("\t-- minimum 1 number");
        System.out.println("\t-- minimum 1 special character");
        System.out.println("============================================");

        System.out.println("Please enter a valid password");
        Scanner sc = new Scanner(System.in);
        String password = sc.nextLine();

        if (password.length() < 8) {
            System.out.println("Password should be at least 8 characters");
            return;
        }

        if (!doesPasswordContainALowerCaseLetter(password)) { //! prefixing means is the result false
            System.out.println("Password contains no lowercase letters");
            return;
        }

        if (!doesPasswordContainAnUppercaseLetter(password)){
            System.out.println("Password contains no uppercase letters");
            return;
        }

        if (!doesPasswordContainANumber(password)){
            System.out.println("Password must contain a number");
            return;
        }

        if(!doesPasswordContainASpecialCharacter(password)){
            System.out.println("Password must contain a special character");
            return;
        }

        System.out.println("Your valid password is: " + password);
    }

    private static boolean doesPasswordContainASpecialCharacter(String password) {
        for (Character c : password.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                return true;
            }
        }
        return false;
    }

    private static boolean doesPasswordContainAnUppercaseLetter(String password) {
        int count = 0;
        while (count < password.length()) {
            if (Character.isUpperCase(password.charAt(count))) {
                return true;
            }
            count++;
        }
         return false;
    }

    private static boolean doesPasswordContainANumber(String password) {
        for (int i = 0; i < password.length(); i++) {
            if (Character.isDigit(password.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    private static boolean doesPasswordContainALowerCaseLetter(String password) {
        int count = 0;
        do{ //a do while loop will always run the condition once.
            if (Character.isLowerCase(password.charAt(count))) {
                return true;
            }
            count++;
        }
        while (count < password.length()-1);
        return false;
    }
}
