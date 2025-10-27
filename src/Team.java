
public class Team {
    private int id;
    private String name;
    private int matches;
    private int wins;
    private int draws;
    private int defeats;
    private int points;
    private int tournamentId;

    public Team(String name, int tournamentId) {
        this.name = name;
        this.tournamentId = tournamentId;
    }

    public Team(int id, String name, int matches, int wins, int draws, int defeats, int points) {
        this.id = id;
        this.name = name;
        this.matches = matches;
        this.wins = wins;
        this.draws = draws;
        this.defeats = defeats;
        this.points = points;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getMatches() { return matches; }
    public int getWins() { return wins; }
    public int getDraws() { return draws; }
    public int getDefeats() { return defeats; }
    public int getPoints() { return points; }
}