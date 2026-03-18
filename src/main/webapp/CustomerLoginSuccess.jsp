<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
body
{
 background-image: url("https://tse3.mm.bing.net/th?id=OIP.eXw1Dh5243OrbdbeJzFyDwHaEK&pid=Api&P=0&h=180");
   background-repeat: no-repeat;
            background-size: cover;
}
</style>
<body style="display:flex; justify-content:center; align-items:center; height:100vh; ">
<div style=" margin-top:20px;background-color:white; padding:20px; border-radius:10px; text-align:center; box-shadow:0px 0px 10px; width:250px; height:100px"><br>
<% 
CustomerBean cb=(CustomerBean)session.getAttribute("cbean");
out.println("Welcome Customer : " + cb.getFullname()+"<br>"+"<br>");
%>
<button style="background-color:blue; border:none;font-size:15px;padding:10px;width:150px;border-radius:10px;">
<a href="viewallbook" style="color:white; text-decoration:none;">View Products</a>
</button>
</div>
</body>
</html>