package test;

import java.io.*;
import java.util.*;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.*;

@SuppressWarnings("serial")
@WebServlet("/viewallbook")
public class ViewAllBookServlet extends HttpServlet
{
protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
{
	HttpSession hs=req.getSession(false);
	if(hs==null)
	{
		req.setAttribute("msg","Session Expired...<br>");
		req.getRequestDispatcher("Msg.jsp").forward(req, res);

	}
	else
	{
		ArrayList<ViewAllBookBean>al=new ViewAllBookDAO().retrieve();
		req.setAttribute("list", al);
		req.getRequestDispatcher("ViewAllBookMsg.jsp").forward(req,res);
	}
}
}