package week8.encryptable;

public class Driver
{
    public static void main(String[] args)
    {
        Encryptable encryptable;
        encryptable = new Password("TheColourOfMagic");
        encryptable.encrypt();
        System.out.println(encryptable.toString());
        encryptable.decrypt();
        System.out.println(encryptable.toString());

        System.out.println("\nIt's a Secret...Shh");
        encryptable = new Secret("I love cheese");
        encryptable.encrypt();
        System.out.println(encryptable.toString());
        encryptable.decrypt();
        System.out.println(encryptable.toString());
    }
}
