package week7.playerstatistics;

import java.text.DecimalFormat;

public class GolfStats extends PlayerStats
{
    private int handicap;
    private int roundsWon;
    private int averageScore;

    public int getAverageScore()
    {
        return averageScore;
    }

    public void setAverageScore(int averageScore)
    {
        this.averageScore = averageScore;
    }

    public int getRoundsWon()
    {
        return roundsWon;
    }

    public void setRoundsWon(int roundsWon)
    {
        this.roundsWon = roundsWon;
    }

    public int getHandicap()
    {
        return handicap;
    }

    public void setHandicap(int handicap)
    {
        this.handicap = handicap;
    }


    @Override
    public String averagePoints()
    {
        DecimalFormat df = new DecimalFormat("#.##");
        return df.format(getAverageScore());
    }

    @Override
    public String toString()
    {
        return "Golf Stats\n" + super.toString() + getAverageScore() + " over par\n";
    }
}
