package test;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CustomerRegisterDao 
{
	int k=0;
    public int reg(CustomerBean cb)
    {
    	try
    	{
    		Connection con = DBConn.getConn();
            PreparedStatement ps = con.prepareStatement("INSERT INTO Customers (id, fullname, dob, gender, address, phno, email) VALUES (?, ?, ?, ?, ?, ?,?)");
            ps.setInt(1, cb.getId());
            ps.setString(2, cb.getFullname());
            ps.setString(3, cb.getDob());
            ps.setString(4, cb.getGender());
            ps.setString(5, cb.getAddress());
            ps.setLong(6, cb.getPhno());
            ps.setString(7, cb.getEmail());
            
            k = ps.executeUpdate();
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    	return k;
    }
}
