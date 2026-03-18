<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>
		<h3 style="color:green; font-size:24px"><%=request.getAttribute("msg")%></h3>
</center>
	<jsp:include page="CustomerLogin.html"/>
</body>
</html>