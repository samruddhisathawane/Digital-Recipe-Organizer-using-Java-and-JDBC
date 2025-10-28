package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

    public class DB {
        // TODO: Update these for your machine
        private static final String URL = "jdbc:mysql://localhost:3306/spicebook?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        private static final String USER = "root";
        private static final String PASSWORD = "SAMruddhi@30";

        static {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver"); // ensure driver loads
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("MySQL JDBC Driver not found.", e);
            }
        }

        public static Connection getConnection() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
    }

