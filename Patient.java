import java.sql.*;

public class Patient {

    public static void addPatient(String name, int age, String disease) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement("INSERT INTO patient(name,age,disease) VALUES(?,?,?)");

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, disease);

        ps.executeUpdate();
        System.out.println("Patient added successfully");
        con.close();
    }
}
