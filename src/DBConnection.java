import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/sportsdb";
    private static final String USER = "root";
    private static final String PASS = "password";

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            System.err.println("Database connection failed. Please check:");
            System.err.println("1. MySQL server is running");
            System.err.println("2. Database 'sportsdb' exists");
            System.err.println("3. MySQL root password is correct");
            System.err.println("4. Run: mysql -u root -p < create_db.sql");
            throw e;
        }
    }
}