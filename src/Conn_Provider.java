import java.sql.Connection;
import java.sql.DriverManager;

public class Conn_Provider {
    static Connection con;

    public static Connection CreateCon() {
        try {
            //load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            String user = "root";
            String pass = "your-password";
            String url = "jdbc:mysql://localhost:3306/student_manage";

            con = DriverManager.getConnection(url, user, pass);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
