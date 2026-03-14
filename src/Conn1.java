import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Conn1 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/prac";
        String user = "root";
        String pass = "your-password";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(url, user, pass);

            Statement statement = conn.createStatement();

            ResultSet res = statement.executeQuery("select * from comp;");

            while (res.next()) {
                System.out.println(res.getInt(1) + " " + res.getString(2));
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
