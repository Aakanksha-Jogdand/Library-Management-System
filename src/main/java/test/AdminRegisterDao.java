package test;

import java.sql.*;

public class AdminRegisterDao {
	int k = 0;

	public int reg(AdminBean ab) {
		try {
			Connection con = DBConn.getConn();
			PreparedStatement ps = con.prepareStatement("INSERT INTO Admin values(?, ?, ?, ?, ?, ?)");
			ps.setString(1, ab.getAdminName());
			ps.setString(2, ab.getAdminpass());
			ps.setString(3, ab.getAdminFName());
			ps.setString(4, ab.getAdminLName());
			ps.setString(5, ab.getAdminMailId());
			ps.setLong(6, ab.getAdminPhNo());

			k = ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return k;
	}
}