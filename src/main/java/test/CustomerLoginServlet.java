package test;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/custlogin")
public class CustomerLoginServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)throws ServletException,IOException
	{
		try
		{
			int Customerid=Integer.parseInt(req.getParameter("cid"));
			String fullname=req.getParameter("fullname");
			
			CustomerLoginDao dao=new CustomerLoginDao();
			CustomerBean cb= dao.login(Customerid, fullname);
			System.out.println(cb);
			if(cb !=null)
			{
				HttpSession hs = req.getSession();
				hs.setAttribute("cbean", cb);
				res.sendRedirect("CustomerLoginSuccess.jsp");
				
			}
			else
			{
				res.sendRedirect("CustomerLoginFailed.jsp");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
