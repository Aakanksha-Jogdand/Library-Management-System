package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

 public class BuyBookDAO
 {
	 BookBean bb=null;
	 public BookBean purchaseBook(int book)
	 {
		 try 
		 {
			 Connection conn = DBConn.getConn();
			 String checkStockQuery = "SELECT * FROM bookdetails WHERE bookid=?";
           PreparedStatement ps1 = conn.prepareStatement(checkStockQuery);
	        ps1.setInt(1, book);
	        ResultSet rs = ps1.executeQuery();
	        
	        if (rs.next())
	        {
	          bb= new BookBean();
	           bb.setBookId(rs.getInt(1));
	           bb.setBookName(rs.getString(2));
	           bb.setAuthorName(rs.getString(3));
	           bb.setBookPrice(rs.getInt(4));
	           bb.setBookQty(rs.getInt(5));
		    }
	       
		 }
		 catch (Exception e)
		 {
	          e.printStackTrace();
		 }
		return bb;
	 }
 }
