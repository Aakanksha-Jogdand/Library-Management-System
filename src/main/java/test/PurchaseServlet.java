package test;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@SuppressWarnings("serial")
@WebServlet("/buy")
public class PurchaseServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		int bookId = Integer.parseInt(request.getParameter("bookid"));
		String bookName=request.getParameter("bookname");
		String authorName=request.getParameter("bookAuthorName");
		double booKPrice=Double.parseDouble(request.getParameter("bookPrice"));
		int bookqty=Integer.parseInt(request.getParameter("bookqty"));
		double totalBill=bookqty*booKPrice;
		boolean status = new PerchaseDao().checkQty(bookId,bookqty);
		System.out.println(status);
		if(status)
		{
			request.setAttribute("msg", "Book Purchased SuccessFully \n Your Bill:");
			int k=new PerchaseDao().update(bookId,bookqty);
			System.out.println("k:"+k);
			BookPerchaseBean bpb=new BookPerchaseBean(bookId,bookName,authorName,booKPrice,bookqty,totalBill);
			request.setAttribute("bb", bpb);
			request.getRequestDispatcher("billBook.jsp").forward(request, response);
		}
		else {
			request.setAttribute("msg", "This Book Is Out Of Stock...Please Wait For Some Days To Purchase This Book");
			request.getRequestDispatcher("billBook.jsp").forward(request, response);
		}
		
	}

}
