import java.sql.*;

public class Doctor {

    public static void addDoctor(String name, String specialization) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement("INSERT INTO doctor(name,specialization) VALUES(?,?)");

        ps.setString(1, name);
        ps.setString(2, specialization);
        ps.executeUpdate();

        System.out.println("Doctor added successfully");
        con.close();
    }
}
