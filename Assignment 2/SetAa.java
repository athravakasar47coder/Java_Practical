import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/SetAa")
public class SetAa extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException{
		res.setContentType("text/html");
		
		PrintWriter out = res.getWriter();
		
		out.println("<html><body>");
		out.println("<h1>Current Date Time " + new java.util.Date() + "</h1>");
		out.println("</body></html>");
		
	}
}
