import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        String url = System.getenv().getOrDefault(
            "DB_URL",
            "jdbc:mysql://localhost:3306/bus_reservation?useSSL=false&serverTimezone=UTC"
        );
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (user == null || password == null) {
            System.err.println("Database credentials are missing. Set DB_USER and DB_PASSWORD.");
            return null;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Database connected.");
            return connection;
        } catch (Exception e) {
            System.err.println("Database connection failed:");
            e.printStackTrace();
            return null;
        }
    }
}