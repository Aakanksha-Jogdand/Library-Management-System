package test;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BookDAO {
	int k=0;
public int addBook(BookBean b)
{
	try {
		Connection con =DBConn.getConn();
		PreparedStatement ps1=con.prepareStatement("insert into bookdetails values(?,?,?,?,?)");
		ps1.setInt(1,b.getBookId());
		ps1.setString(2,b.getBookName());
		ps1.setString(3,b.getAuthorName());
		ps1.setDouble(4, b.getBookPrice());
		ps1.setInt(5,b.getBookQty());
				k=ps1.executeUpdate();
	}catch(Exception e) {
		e.printStackTrace();
	}
	return k;
	
}
}