import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/SetAb")
public class SetAb extends HttpServlet
{
    public void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>HTTP Request Information</h2>");

        out.println("Client IP Address: " + request.getRemoteAddr() + "<br>");
        out.println("Browser Type: " + request.getHeader("User-Agent") + "<br>");
        out.println("Request Method: " + request.getMethod() + "<br>");
        out.println("Server Name: " + request.getServerName() + "<br>");
        out.println("Server Port: " + request.getServerPort() + "<br>");

        out.println("<h2>Server Information</h2>");

        out.println("Operating System: " + System.getProperty("os.name") + "<br>");
        out.println("OS Version: " + System.getProperty("os.version") + "<br>");
        out.println("Java Version: " + System.getProperty("java.version") + "<br>");

        out.println("<h2>Loaded Servlets</h2>");

        ServletContext context = getServletContext();

        out.println("Servlet Name: " + getServletName() + "<br>");

        out.println("</body></html>");
    }
}