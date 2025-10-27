import java.sql.*;

public class test_connection {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();
            System.out.println("✅ Database connection successful!");
            
            // Test if tables exist
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SHOW TABLES");
            System.out.println("📋 Available tables:");
            while (rs.next()) {
                System.out.println("  - " + rs.getString(1));
            }
            
            // Test tournaments table
            rs = st.executeQuery("SELECT COUNT(*) as count FROM tournaments");
            if (rs.next()) {
                System.out.println("🏆 Tournaments in database: " + rs.getInt("count"));
            }
            
            con.close();
        } catch (SQLException e) {
            System.err.println("❌ Database connection failed:");
            System.err.println("Error: " + e.getMessage());
            System.err.println("");
            System.err.println("Please check:");
            System.err.println("1. MySQL server is running");
            System.err.println("2. Database 'sportsdb' exists");
            System.err.println("3. Update credentials in DBConnection.java");
            System.err.println("4. Run ./setup_database.sh to create the database");
        }
    }
}

