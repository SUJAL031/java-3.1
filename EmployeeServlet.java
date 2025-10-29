import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Sample code for JDBC (won’t execute on ByteXL)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/testdb", "root", "root");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Employee");

            while (rs.next()) {
                System.out.println(rs.getInt("EmpID") + " " + rs.getString("Name"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Added so ByteXL can run it
    public static void main(String[] args) {
        System.out.println("This is a JDBC Servlet program. Deploy it on a Tomcat server to execute.");
    }
}

