package week4;

import java.util.Random;
import java.util.Scanner;

public class PinEncryption
{
    public static void main(String[] args)
    {


        int pin = PinEncryption.pinInput();
        int rand1 = PinEncryption.randomNumber();
        int rand2 = PinEncryption.randomNumber();

        String hexPin = PinEncryption.encrypt(pin);
        String hexRand1 = PinEncryption.encrypt(rand1);
        String hexRand2 = PinEncryption.encrypt(rand2);

        String encryptedPin = hexRand1 +hexPin + hexRand2;

        System.out.println("Your encrypted pin is: ");
        System.out.println(encryptedPin);

    }

    public static String encrypt(int pin)
    {
        String encryptedPin;
        encryptedPin = String.format("%04x", pin);
        return encryptedPin;
    }

    public static int randomNumber()
    {
        Random rand = new Random();
        return rand.nextInt(64535) + 1001;
    }

    public static int pinInput()
    {
        Scanner sc = new Scanner(System.in);
        int pin;
        System.out.print("Enter a 4 digit pin to encrypt: ");
        pin = sc.nextInt();
        return pin;
    }
}
