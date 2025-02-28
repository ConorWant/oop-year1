package week5;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Book2
{
    private String title;
    private String author;
    private String publisher;
    private String copyrightDate;
    static Scanner sc = new Scanner(System.in);

    public Book2()
    {
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getAuthor()
    {
        return author;
    }

    public void setAuthor(String author)
    {
        this.author = author;
    }

    public String getPublisher()
    {
        return publisher;
    }

    public void setPublisher(String publisher)
    {
        this.publisher = publisher;
    }

    public String getCopyrightDate()
    {
        return copyrightDate;
    }

    public void setCopyrightDate(String copyrightDate)
    {
        this.copyrightDate = copyrightDate;
    }

    public static void run()
    {

        Book2.intro();
        boolean go = true;
        while (go)
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Would you like to add to (add) or view (view) your bookshelf? (q to quit) ");
            String answer = sc.nextLine();

            if (answer.equalsIgnoreCase("view"))
            {
                Book2.viewBookshelf();
            }
            else if (answer.equalsIgnoreCase("add"))
            {
                Book2.addToBookshelf();
            }
            else if (answer.equalsIgnoreCase("q"))
            {
                go = false;
            }
        }
    }
    public static void addToBookshelf()
    {
        Book2 book = new Book2();
        System.out.print("Enter Book title: ");
        book.setTitle(sc.nextLine());

        System.out.print("Enter Book author: ");
        book.setAuthor(sc.nextLine());

        System.out.print("Enter Book Publisher: ");
        book.setPublisher(sc.nextLine());

        System.out.print("Enter Book Copyright Date: ");
        book.setCopyrightDate(sc.nextLine());


        try
        {
            FileWriter file = new FileWriter("C:\\Users\\conor\\IdeaProjects\\oop-portfolio-2025-Conor-95\\code\\week5\\bookshelf.txt", true);
            file.write(book.getTitle() + "|" + book.getAuthor() + "|" + book.getPublisher() + "|" + book.getCopyrightDate() + "\n");
            file.close();
        }
        catch (IOException e)
        {
            System.out.println("Invalid book data");
        }
    }

    public static void viewBookshelf()
    {
        System.out.println("\n-----------------------------------------------\n");
        try
        {
            File bookshelf = new File("C:\\Users\\conor\\IdeaProjects\\oop-portfolio-2025-Conor-95\\code\\week5\\bookshelf.txt");
            Scanner myReader = new Scanner(bookshelf);
            while (myReader.hasNext())
            {
                String line = myReader.nextLine();
                String[] book  = line.split("\\|");
                for (int i = 0; i < book.length; i++)
                {
                    if (i == 0)
                    {

                        System.out.println("Title\t\t\t\t" + book[i]);
                    }
                    else if (i == 1)
                    {
                        System.out.println("Author\t\t\t\t" + book[i]);
                    }
                    else if (i == 2)
                    {
                        System.out.println("Publisher\t\t\t" + book[i]);
                    }
                    else
                    {
                        System.out.println("Copyright date\t\t" + book[i] + "\n");
                        System.out.println("-----------------------------------------------\n");
                    }
                }
            }
        }
        catch (FileNotFoundException e)
        {
            System.out.println("File not found");
        }
    }

    public static void intro()
    {
        System.out.println("*********************************");
        System.out.println("\tWelcome to your bookshelf");
        System.out.println("*********************************\n");
    }

    @Override
    public String toString()
    {
        return "Book Title:\t\t " + getTitle() + "\nAuthor:\t\t\t " + getAuthor() + "\nPublisher:\t\t " + getPublisher()
                + "\nCopyright Date:\t " + getCopyrightDate() + "\n\n";
    }
}

