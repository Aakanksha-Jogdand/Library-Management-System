package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerLoginDao 
{
	public CustomerBean cb=null;
	public CustomerBean login(int customerid,String fullname)
	{
		try {
			System.out.println(customerid+"    "+fullname);
	        Connection con =DBConn.getConn();
	        PreparedStatement ps = con.prepareStatement("SELECT * FROM Customers WHERE id=? AND fullname=?");
	        ps.setInt(1, customerid);
	        ps.setString(2, fullname);

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) 
	        {
	        	System.out.println();
	            cb = new CustomerBean();
	            cb.setId(rs.getInt(1));
	            cb.setFullname(rs.getString(2));
	        }
	   }
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return cb;
  }
}
