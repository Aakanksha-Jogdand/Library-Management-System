package test;

public class AdminBean 
{
	private String AdminName;
	private String Adminpass;
	private String AdminFName;
	private String AdminLName;
	private String AdminMailId;
	private long AdminPhNo;
	
	public AdminBean() 
	{
		super();
	}

	public String getAdminName() {
		return AdminName;
	}

	public void setAdminName(String adminName) {
		AdminName = adminName;
	}

	public String getAdminpass() {
		return Adminpass;
	}

	public void setAdminpass(String adminpass) {
		Adminpass = adminpass;
	}

	public String getAdminFName() {
		return AdminFName;
	}

	public void setAdminFName(String adminFName) {
		AdminFName = adminFName;
	}

	public String getAdminLName() {
		return AdminLName;
	}

	public void setAdminLName(String adminLName) {
		AdminLName = adminLName;
	}

	public String getAdminMailId() {
		return AdminMailId;
	}

	public void setAdminMailId(String adminMailId) {
		AdminMailId = adminMailId;
	}

	public long getAdminPhNo() {
		return AdminPhNo;
	}

	public void setAdminPhNo(long adminPhNo) {
		AdminPhNo = adminPhNo;
	}
}
