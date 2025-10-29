/* 
HTML FORM (for reference)
<form action="LoginServlet" method="post">
    Username: <input type="text" name="username">
    Password: <input type="password" name="password">
    <input type="submit" value="Login">
</form>
*/

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

// Actual servlet logic
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        if ("admin".equals(user) && "1234".equals(pass)) {
            out.println("Welcome, " + user + "!");
        } else {
            out.println("Invalid credentials!");
        }
    }

    // Added for ByteXL compiler compatibility
    public static void main(String[] args) {
        System.out.println("This is a servlet program. Please deploy on Tomcat to execute.");
    }
}

