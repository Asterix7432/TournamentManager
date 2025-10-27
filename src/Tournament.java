
public class Tournament {
    private int id;
    private String name;
    private String sport;

    public Tournament(int id, String name, String sport) {
        this.id = id;
        this.name = name;
        this.sport = sport;
    }

    public Tournament(String name, String sport) {
        this.name = name;
        this.sport = sport;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSport() { return sport; }
}