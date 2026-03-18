package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@SuppressWarnings("serial")
@WebServlet("/deletebook")
public class DeleteBookServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
	{
		int BookId=Integer.parseInt(req.getParameter("bookid"));
		DeleteBookBean db=new DeleteBookBean();
		db.setBookId(BookId);

		int k=new DeleteBookDAO().reg(db);
		if(k>0)
		{
			req.setAttribute("msg","book deleted successfully");
			System.out.println("success"+k);
		}
		else
		{
			req.setAttribute("msg", "Book detils not deleted....");
			System.out.println("failed.."+k);
		}
		req.getRequestDispatcher("DeleteBookMsg.jsp").forward(req, res);
		
		
	}
	

}