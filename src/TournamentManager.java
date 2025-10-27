
import java.sql.*;
import java.util.*;

public class TournamentManager {

    public void createTournament(String name, String sport) {
        String query = "INSERT INTO tournaments (name, sport) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, name);
            ps.setString(2, sport);
            ps.executeUpdate();
            System.out.println("✅ Tournament created successfully!");
        } catch (SQLException e) {
            System.err.println("Database Error: " + e.getMessage());
            System.err.println("Please check:");
            System.err.println("1. MySQL server is running");
            System.err.println("2. Database 'sportsdb' exists");
            System.err.println("3. Database credentials in DBConnection.java are correct");
            e.printStackTrace();
        }
    }

    public List<Tournament> getAllTournaments() {
        List<Tournament> tournaments = new ArrayList<>();
        String query = "SELECT * FROM tournaments";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                tournaments.add(new Tournament(rs.getInt("id"), rs.getString("name"), rs.getString("sport")));
            }
        } catch (SQLException e) {
            System.err.println("Database Error: " + e.getMessage());
            System.err.println("Please check:");
            System.err.println("1. MySQL server is running");
            System.err.println("2. Database 'sportsdb' exists");
            System.err.println("3. Database credentials in DBConnection.java are correct");
            e.printStackTrace();
        }
        return tournaments;
    }

    public void addTeam(String name, int tournamentId) {
        String query = "INSERT INTO teams (name, tournament_id, matches, wins, draws, defeats, points) VALUES (?, ?, 0, 0, 0, 0, 0)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, name);
            ps.setInt(2, tournamentId);
            ps.executeUpdate();
            System.out.println("✅ Team added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void listTeams(int tournamentId) {
        String query = "SELECT * FROM teams WHERE tournament_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            ps.setInt(1, tournamentId);
            System.out.println("\n--- Teams ---");
            while (rs.next()) {
                System.out.printf("%s | Matches: %d | Wins: %d | Draws: %d | Defeats: %d | Points: %d%n",
                        rs.getString("name"),
                        rs.getInt("matches"),
                        rs.getInt("wins"),
                        rs.getInt("draws"),
                        rs.getInt("defeats"),
                        rs.getInt("points"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateTeamResult(String name, int tournamentId, int matches, int wins, int draws, int defeats) {
        int points = (wins * 3) + (draws * 1); // auto-calculate
        String query = "UPDATE teams SET matches=?, wins=?, draws=?, defeats=?, points=? WHERE name=? AND tournament_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, matches);
            ps.setInt(2, wins);
            ps.setInt(3, draws);
            ps.setInt(4, defeats);
            ps.setInt(5, points);
            ps.setString(6, name);
            ps.setInt(7, tournamentId);

            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Team updated successfully!");
            else System.out.println("❌ Team not found!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void displayPointsTable(int tournamentId) {
        String query = "SELECT * FROM teams WHERE tournament_id=? ORDER BY points DESC, wins DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            ps.setInt(1, tournamentId);
            System.out.println("\n--- Points Table ---");
            System.out.println("Name | Matches | Wins | Draws | Defeats | Points");
            System.out.println("------------------------------------------------");
            while (rs.next()) {
                System.out.printf("%s | %d | %d | %d | %d | %d%n",
                        rs.getString("name"),
                        rs.getInt("matches"),
                        rs.getInt("wins"),
                        rs.getInt("draws"),
                        rs.getInt("defeats"),
                        rs.getInt("points"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}