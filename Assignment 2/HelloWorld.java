import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/HelloWorld")
public class HelloWorld extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException{
		res.setContentType("text/html");
		
		PrintWriter out = res.getWriter();
		
		out.println("<html><body>");
		out.println("<h1>Hello, World!</h1>");
		out.println("</body></html>");
		
	}
}
