import java.sql.*;

public class App {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/yourDB", "root", "Srishti123!");
            System.out.println("Connected to MySQL!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
