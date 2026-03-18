package test;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteBookDAO 
{
	int k=0;
	public int reg(DeleteBookBean db)
	{
		try {
			Connection con =DBConn.getConn();
			PreparedStatement ps1=con.prepareStatement("delete from bookdetails where bookId=?");
			ps1.setInt(1,db.getBookId());
			
			k=ps1.executeUpdate();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		return k;
	}
}
