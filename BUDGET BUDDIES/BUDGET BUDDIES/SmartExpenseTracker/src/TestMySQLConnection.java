import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestMySQLConnection {
    public static void main(String[] args) {
        // MySQL connection details
        String url = "jdbc:mysql://localhost:3306/expense_tracker?useSSL=false&serverTimezone=UTC\r\n" + //
                        ""; // replace with your DB name
        String user = "root"; // your MySQL username
        String password = "Srishti123!"; // your MySQL password

        try {
            // Establish connection
            Connection conn = DriverManager.getConnection(url, user, password);

            // If connection is successful
            System.out.println("Connection Successful!");
            conn.close(); // close the connection

        } catch (SQLException e) {
            // If connection fails, print the error
            System.out.println("Connection Failed!");
            e.printStackTrace();
        }
    }
}
