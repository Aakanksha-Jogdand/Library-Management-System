package test;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/admLogin")
public class LoginServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)throws ServletException,IOException
	{
		try
		{
			String adminName=req.getParameter("aname");
			String adminPass=req.getParameter("apwd");
			
			AdminLoginDao dao=new AdminLoginDao();
			AdminBean ab= dao.login(adminName, adminPass);
			System.out.println(ab);
			if(ab !=null)
			{
				HttpSession hs = req.getSession();
				hs.setAttribute("abean", ab);
				res.sendRedirect("loginSuccess.jsp");
				
			}
			else
			{
				HttpSession hs = req.getSession();
				hs.setAttribute("abean", ab);
				res.sendRedirect("LoginFailed.jsp");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}


