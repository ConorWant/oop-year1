package week7.playerstatistics;

public class RugbyStats extends PlayerStats
{
    private int triesScored;
    private int conversionsScored;
    private int penaltiesScored;
    private int dropGoalsScored;

    public RugbyStats()
    {
    }

    public int getTriesScored()
    {
        return triesScored;
    }

    public void setTriesScored(int triesScored)
    {
        this.triesScored = triesScored;
    }

    public int getConversionsScored()
    {
        return conversionsScored;
    }

    public void setConversionsScored(int conversionsScored)
    {
        this.conversionsScored = conversionsScored;
    }

    public int getPenaltiesScored()
    {
        return penaltiesScored;
    }

    public void setPenaltiesScored(int penaltiesScored)
    {
        this.penaltiesScored = penaltiesScored;
    }

    public int getDropGoalsScored()
    {
        return dropGoalsScored;
    }

    public void setDropGoalsScored(int dropGoalsScored)
    {
        this.dropGoalsScored = dropGoalsScored;
    }

    @Override
    public double averagePoints()
    {
        return (double) (getTriesScored() * 5 + getConversionsScored() * 2 + getPenaltiesScored() * 3 + getDropGoalsScored() * 3) / getMatchesPlayed();
    }

    @Override
    public String toString()
    {
        return super.toString() + " and scores an average of " + averagePoints() + " points per rugby match";
    }
}
