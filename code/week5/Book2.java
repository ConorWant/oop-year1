package week5;

import java.io.FileWriter;
import java.io.IOException;

public class Book2
{
    private String title;
    private String author;
    private String publisher;
    private String copyrightDate;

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

