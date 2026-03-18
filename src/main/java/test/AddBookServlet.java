package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@SuppressWarnings("serial")
@WebServlet("/addbook")
public class AddBookServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
	{
		int BookId=Integer.parseInt(req.getParameter("bookid"));
		String BookName=req.getParameter("bookname");
		String BookAuthorname=req.getParameter("bookauthorname");
		Double BookPrice=Double.parseDouble(req.getParameter("bookprice"));
		int Bookqty=Integer.parseInt(req.getParameter("bookqty"));
		AddBookBean ab=new AddBookBean();
		ab.setBookId(BookId);
		ab.setBookName(BookName);
		ab.setBookAuthorName(BookAuthorname);
		ab.setBookPrice(BookPrice);
		ab.setBookQty(Bookqty);
		int k=new AddBookDAO().reg(ab);
		if(k>0)
		{
			req.setAttribute("msg","book details added successfully");
			System.out.println("success"+k);
		}
		else
		{
			req.setAttribute("msg", "Book detils not added....");
			System.out.println("failed.."+k);
		}
		req.getRequestDispatcher("AddBookMsg.jsp").forward(req, res);
		
		
	}
	

}