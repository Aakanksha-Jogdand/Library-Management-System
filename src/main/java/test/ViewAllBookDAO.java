package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ViewAllBookDAO
{
	public ArrayList<ViewAllBookBean> al=new ArrayList<ViewAllBookBean>();
	public ArrayList<ViewAllBookBean> retrieve()
	{
		try {
			Connection con =DBConn.getConn();
			PreparedStatement ps1=con.prepareStatement("select * from BookDetails");
			
			ResultSet rs1=ps1.executeQuery();
			while(rs1.next())
			{
				ViewAllBookBean vb=new ViewAllBookBean();
				vb.setBookId(rs1.getInt(1));
				vb.setBookName(rs1.getString(2));
				vb.setBookAuthorName(rs1.getString(3));
				vb.setBookPrice(rs1.getDouble(4));
				vb.setBookQty(rs1.getInt(5));
				al.add(vb);
			}
		    }
			catch(Exception e)
			{
				e.printStackTrace();
			}
		return al;
	}
}
