package test;

import java.sql.*;

public class DBConn 
{
	
	private DBConn() {}
	private static Connection con=null;
	static {
		try
		{
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","M1");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static Connection getConn()
	{
		return con;
	}
}
