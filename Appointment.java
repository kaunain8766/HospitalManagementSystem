import java.sql.*;

public class Appointment {

    public static void bookAppointment(int pid, int did, String date) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement("INSERT INTO appointment(pid,did,date) VALUES(?,?,?)");

        ps.setInt(1, pid);
        ps.setInt(2, did);
        ps.setString(3, date);
        ps.executeUpdate();

        System.out.println("Appointment booked");
        con.close();
    }
}
