package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UpdateBookDAO
{
	int k=0;
	public int update(int bookid,String bookname,String bookauthorname,int bookPrice,int bookqty)
	{
		try {
			Connection con =DBConn.getConn();
			PreparedStatement verify = con.prepareStatement("select * from BookDetails where bookid=?");
			PreparedStatement ps1=con.prepareStatement("update bookdetails set bookName=?,bookAuthorName=?,bookPrice=?,bookQty=? where bookId=?");
			verify.setInt(1, bookid);
			ResultSet rs = verify.executeQuery();
			
			if(rs.next())
			{
				int id=rs.getInt(1);
				
				if(id==bookid)
				{
					ps1.setInt(5, bookid);
					ps1.setString(1, bookname);
					ps1.setString(2, bookauthorname);
					ps1.setInt(3, bookPrice);
					ps1.setInt(4, bookqty);
					
					k=ps1.executeUpdate();
				}
			}
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		return k;
	}
	public int updateQty(int bookId, int quantityPurchased) {
		// TODO Auto-generated method stub
		return 0;
	}
}

