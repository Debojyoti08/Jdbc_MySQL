import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Student_Data {
    public static boolean insertStudent_toDB(Student st) {
        boolean f = false;
        try {
            Connection con = Conn_Provider.CreateCon();
            String q = "insert into students (sname, sphone, scity) values(?, ?, ?)";
            //PreparedStatement
            PreparedStatement stmt = con.prepareStatement(q);
            //set values of parameters
            stmt.setString(1, st.getName());
            stmt.setInt(2, st.getPhno());
            stmt.setString(3, st.getCity());

            stmt.executeUpdate();
            f = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f;
    }

    public static boolean delete(int stuid) {
        boolean f = false;
        try {
            Connection con = Conn_Provider.CreateCon();
            String q = "delete from students where sid = ?";
            //PreparedStatement
            PreparedStatement stmt = con.prepareStatement(q);
            //set values of parameters
            stmt.setInt(1, stuid);

            stmt.executeUpdate();
            f = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f;
    }
    public static void showdetails() {
        boolean f = false;
        try {
            Connection con = Conn_Provider.CreateCon();
            String q = "select * from students";
            Statement stmt = con.createStatement();

            ResultSet set = stmt.executeQuery(q);
            while (set.next()) {
                int id = set.getInt(1);
                String name = set.getString(2);
                int phn = set.getInt(3);
                String city = set.getString(4);

                System.out.println("Id: " + id + ", Name" + name + ", Phnno: " + phn + ", City: " + city);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
