package test;

import java.sql.*;

public class AdminLoginDao 
{
	public AdminBean ab=null;
	public AdminBean login(String adminName,String adminPass)
	{
		try {
			System.out.println(adminName+"    "+adminPass);
	        Connection con =DBConn.getConn();
	        PreparedStatement ps = con.prepareStatement("SELECT * FROM Admin WHERE AdminName=? AND AdminPass=?");
	        ps.setString(1, adminName);
	        ps.setString(2, adminPass);

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) 
	        {
	        	System.out.println();
	            ab = new AdminBean();
	            ab.setAdminName(rs.getString(1));
	            ab.setAdminpass(rs.getString(2));
	            ab.setAdminFName(rs.getString(3));
	        }
	   }
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return ab;
  }
}