package test;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddBookDAO
{
	int k=0;
	public int reg(AddBookBean ab)
	{
		try {
			Connection con =DBConn.getConn();
			PreparedStatement ps1=con.prepareStatement("insert into BookDetails values(?,?,?,?,?)");
			ps1.setInt(1,ab.getBookId());
			ps1.setString(2,ab.getBookName());
			ps1.setString(3, ab.getBookAuthorName());
			ps1.setDouble(4, ab.getBookPrice());
			ps1.setInt(5,ab.getBookQty());
			
			
			k=ps1.executeUpdate();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		return k;
	}
}
