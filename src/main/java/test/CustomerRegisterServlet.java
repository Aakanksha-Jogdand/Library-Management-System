package test;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/custRegister")

public class CustomerRegisterServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException, IOException
	{
		Integer CustomerId=Integer.parseInt(req.getParameter("cid"));
		String FullName=req.getParameter("fullname");
		String DateofBirth=req.getParameter("dob");
		String Gender=req.getParameter("gender");
		String Address=req.getParameter("address");
		Long PhoneNumber=Long.parseLong(req.getParameter("phno"));
		String EmailAddress=req.getParameter("email");
		
		CustomerBean cb=new CustomerBean();
		cb.setId(CustomerId);
		cb.setFullname(FullName);
		cb.setDob(DateofBirth);
		cb.setGender(Gender);
		cb.setAddress(Address);
		cb.setPhno(PhoneNumber);
		cb.setEmail(EmailAddress);
		
	int k=new CustomerRegisterDao().reg(cb);
	if(k>0)
	{
		req.setAttribute("msg","registration successful with id : "+cb.getId());
	}
	else
	{
		req.setAttribute("msg","registration failed");
	}
	req.getRequestDispatcher("CustomerRegisterSuccess.jsp").forward(req, res);
	}
}
