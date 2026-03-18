package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/buyBook")
public class BuyBookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
   	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
   		 int bookId = Integer.parseInt(request.getParameter("bookId"));
   	 
   	 BuyBookDAO dao = new BuyBookDAO();
   	BookBean bb = dao.purchaseBook(bookId);
   	 if (bb!=null) {
   	    request.setAttribute("bbean", bb);
   	    
   	 } else {
   	    request.setAttribute("msg","Invalid Book Details!!!!!");
   	}
   	 request.getRequestDispatcher("buyBook.jsp").forward(request, response);
   	}
}