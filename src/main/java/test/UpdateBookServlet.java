package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@SuppressWarnings("serial")
@WebServlet("/updatebook")
public class UpdateBookServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
	{
		int BookId=Integer.parseInt(req.getParameter("bookid"));
		
		String BookName=req.getParameter("ubookname");
		String BookAuthorname=req.getParameter("ubookauthorname");
		int BookPrice=Integer.parseInt(req.getParameter("ubookprice"));
		int Bookqty=Integer.parseInt(req.getParameter("ubookqty"));
		
		int k=new UpdateBookDAO().update(BookId,BookName,BookAuthorname,BookPrice,Bookqty);
		if(k>0)
		{
			req.setAttribute("msg","book details updated successfully");
			//System.out.println("success"+k);
		}
		else
		{
			req.setAttribute("msg", "Book detils not updated....");
			//System.out.println("failed.."+k);
		}
		req.getRequestDispatcher("UpdateBookMsg.jsp").forward(req, res);
		
		
	}
	

}