package week7.playerstatistics;

import java.text.DecimalFormat;

public class CricketStats extends PlayerStats
{
    private int sixes;
    private int fours;
    private int triples;
    private int doubles;
    private int singles;
    private int caughtOuts;


    public int getCaughtOuts()
    {
        return caughtOuts;
    }

    public void setCaughtOuts(int caughtOuts)
    {
        this.caughtOuts = caughtOuts;
    }



    public int getSingles()
    {
        return singles;
    }

    public void setSingles(int singles)
    {
        this.singles = singles;
    }

    public int getDoubles()
    {
        return doubles;
    }

    public void setDoubles(int doubles)
    {
        this.doubles = doubles;
    }

    public int getTriples()
    {
        return triples;
    }

    public void setTriples(int triples)
    {
        this.triples = triples;
    }

    public int getFours()
    {
        return fours;
    }

    public void setFours(int fours)
    {
        this.fours = fours;
    }

    public int getSixes()
    {
        return sixes;
    }

    public void setSixes(int sixes)
    {
        this.sixes = sixes;
    }

    @Override
    public String averagePoints()
    {
        DecimalFormat df = new DecimalFormat("#.##");
        return df.format((double) (getSixes() * 6 + getFours() * 4 + getSingles() + getDoubles() * 2 +
                getTriples() * 3) / getMatchesPlayed());
    }

    @Override
    public String toString()
    {
        return "Cricket Stats\n" + super.toString() + averagePoints() + " runs " + getCaughtOuts() + " outs\n";
    }
}
