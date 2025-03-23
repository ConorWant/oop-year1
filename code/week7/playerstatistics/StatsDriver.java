package week7.playerstatistics;

public class StatsDriver
{
    public static void main(String[] args)
    {
        RugbyStats rugby = new RugbyStats();
        rugby.setFirstName("Conor");
        rugby.setLastName("Barron");
        rugby.setAge(29);
        rugby.setHeight(1.8);
        rugby.setWeight(105);
        rugby.setMatchesPlayed(10);
        rugby.setTriesScored(5);
        rugby.setConversionsScored(2);
        System.out.println(rugby);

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

        GolfStats golf = new GolfStats();
        golf.setFirstName("Conor");
        golf.setLastName("Barron");
        golf.setAge(29);
        golf.setHeight(1.8);
        golf.setWeight(105);
        golf.setMatchesPlayed(112);
        golf.setHandicap(13);
        golf.setRoundsWon(34);
        golf.setAverageScore(6);
        System.out.println(golf);
    }
}