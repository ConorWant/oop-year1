package week7.playerstatistics;

public class StatsDriver
{
    public static void main(String[] args)
    {
        RugbyStats stats = new RugbyStats();
        stats.setFirstName("Conor");
        stats.setLastName("Barron");
        stats.setAge(29);
        stats.setHeight(1.8);
        stats.setWeight(105);
        stats.setMatchesPlayed(10);
        stats.setTriesScored(5);
        stats.setConversionsScored(2);
        System.out.println(stats);

        CricketStats cricket = new CricketStats();
        cricket.setFirstName("Conor");
        cricket.setLastName("Barron");
        cricket.setAge(29);
        cricket.setHeight(1.8);
        cricket.setWeight(105);
        cricket.setMatchesPlayed(15);
        cricket.setSixes(57);
        cricket.setFours(76);
        cricket.setDoubles(12);
        cricket.setCaughtOuts(3);
        System.out.println(cricket);
    }
}
