package test;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/admRegister")
public class RegisterSetvlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException, IOException
	{
		String aN=req.getParameter("aname");
		String pw=req.getParameter("apass");
		String fN=req.getParameter("afname");
		String lN=req.getParameter("alname");
		String mid=req.getParameter("amailid");
		Long pno=Long.parseLong(req.getParameter("aphno"));
		AdminBean ab=new AdminBean();
		ab.setAdminName(aN);
		ab.setAdminpass(pw);
		ab.setAdminFName(fN);
		ab.setAdminLName(lN);
		ab.setAdminMailId(mid);
		ab.setAdminPhNo(pno);
	int k=new AdminRegisterDao().reg(ab);
	if(k>0)
	{
		req.setAttribute("msg","Your Registration successfull");
		req.getRequestDispatcher("Msg.jsp").forward(req, res);
	}
	else
	{
		req.setAttribute("msg","Registration failed");
	}
	req.getRequestDispatcher("RegistrationFailed.jsp").forward(req, res);
	}
}        