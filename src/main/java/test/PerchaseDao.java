package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PerchaseDao {

	public boolean status;
	public boolean checkQty(int id,int qty)
	{
		try {
			Connection conn = DBConn.getConn();
			PreparedStatement ps1=conn.prepareStatement("Select * from bookdetails where bookid=? ");
		    ps1.setInt(1, id);
		    ResultSet rs = ps1.executeQuery();
		    if(rs.next())
		    {
		    	int quantity = rs.getInt(5);
		    	if(qty<=quantity)
		    		status=true;
		    }
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	public int update(int id,int qty)
	{
		int k=0;
		try {
			Connection conn = DBConn.getConn();
			PreparedStatement ps1=conn.prepareStatement("update bookdetails set BOOKQTY=BOOKQTY-? where bookid=?");
		    ps1.setInt(2, id);
		    ps1.setInt(1, qty);
		    k = ps1.executeUpdate();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return k;
	}
}
