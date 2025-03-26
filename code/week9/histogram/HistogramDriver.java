package week9.histogram;

public class HistogramDriver
{
    public static void main(String[] args)
    {
        System.out.println("---RANDOM NUMBER HISTOGRAM---");

        Histogram histogram = new Histogram(200);
        histogram.drawTable(100);
    }

}
