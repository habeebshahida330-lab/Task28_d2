
import java.sql.*;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "admin@123";

        return DriverManager.getConnection(url, username, password);
    }
}
