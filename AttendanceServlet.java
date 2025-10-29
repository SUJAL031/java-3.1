import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AttendanceServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // JDBC insert simulation
        System.out.println("Simulating attendance submission...");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "root");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Attendance(StudentID, Date, Status) VALUES (?, ?, ?)");
            ps.setInt(1, 101);
            ps.setString(2, "2025-10-30");
            ps.setString(3, "Present");

            ps.executeUpdate();
            con.close();

            System.out.println("Attendance inserted successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Added for ByteXL run compatibility
    public static void main(String[] args) {
        System.out.println("This is a JSP + Servlet program. Use Tomcat for actual execution.");
    }
}
