import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/mess_management";
            String user = "root";
            String password = "1234";

            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}