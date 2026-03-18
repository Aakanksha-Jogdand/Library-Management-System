package test;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/logout")
public class LogoutServlet  extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req,HttpServletResponse res)
	throws ServletException,IOException
    {
		HttpSession hs = req.getSession();
		if(hs!=null)
		{
		hs.invalidate();
		}
		else
		{
			System.out.println("No active session found");
		}
		req.getRequestDispatcher("Logout.jsp").forward(req, res);
	}
}
