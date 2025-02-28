package week5;

public class Bookshelf
{
    public static void main(String[] args)
    {
        Book.intro();

        Book book1 = new Book();
        book1.setTitle("The Lord of the Rings");
        book1.setAuthor("J. R. R. Tolkien");
        book1.setPublisher("Allen & Unwin");
        book1.setCopyrightDate("1954");
        System.out.println(book1.toString());

        Book book2 = new Book();
        book2.setTitle("The Colour of Magic");
        book2.setAuthor("Terry Pratchett");
        book2.setPublisher("Penguin");
        book2.setCopyrightDate("1983");
        System.out.println(book2.toString());

        Book book3 = new Book();
        book3.setTitle("The Hitchhiker's Guide to the Galaxy");
        book3.setAuthor("Douglas Adams");
        book3.setPublisher("Weidenfeld & Nicolson");
        book3.setCopyrightDate("1995");
        System.out.println(book3.toString());
    }
}
