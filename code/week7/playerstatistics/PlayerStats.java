package week7.playerstatistics;

abstract public class PlayerStats
{
    private double height;
    private int weight;
    private int age;
    private String firstName;
    private String lastName;
    private int matchesPlayed;

    abstract public String averagePoints();

    public int getMatchesPlayed()
    {
        return matchesPlayed;
    }

    public void setMatchesPlayed(int matchesPlayed)
    {
        this.matchesPlayed = matchesPlayed;
    }

    public PlayerStats()
    {
    }

    public double getHeight()
    {
        return height;
    }

    public void setHeight(double height)
    {
        this.height = height;
    }

    public int getWeight()
    {
        return weight;
    }

    public void setWeight(int weight)
    {
        this.weight = weight;
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int age)
    {
        this.age = age;
    }

    public String getFirstName()
    {
        return firstName;
    }

    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    public String getLastName()
    {
        return lastName;
    }

    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }

    @Override
    public String toString()
    {
        return "Name\t\t\tHeight\t\tWeight\t\tAge\t\tAverage Score\n" +
                getFirstName() + " " + getLastName() + "\t" + getHeight() + "\t\t\t" + getWeight() + "\t\t\t" + getAge() +"\t\t";

    }
}
