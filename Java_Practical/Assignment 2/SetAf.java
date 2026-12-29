import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/SetAf")
public class SetAf extends HttpServlet
{
    public void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        Calendar cal = Calendar.getInstance();
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        
        String msg;
        
        if(hour >= 5 && hour < 12) {
        	msg = "Good Morning";
        }
        else if (hour >= 12 && hour < 17){
        	msg = "Good Afternoon";
        }
        else if (hour >= 17 && hour < 21){
        	msg = "Good Evening";
        }
        else {
        	msg = "Good Night";
        }
        
        out.println("<html><body>");
        out.println("Greeting: " + msg + "</br>");
        out.println("</body></html>");
    }
}