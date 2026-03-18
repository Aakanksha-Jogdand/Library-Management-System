<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f4f9;
        margin: 0;
        padding: 0;
    }

    h3 {
        color: #333;
        text-align: center;
        padding: 20px;
        background-color: #e0e0e0;
        border-radius: 5px;
        margin-top: 50px;
    }

    a {
        display: block;
        text-align: center;
        margin-top: 20px;
        font-size: 16px;
        color: #007bff;
        text-decoration: none;
    }

    a:hover {
        text-decoration: underline;
    }

    .content-container {
        max-width: 800px;
        margin: 0 auto;
        padding: 20px;
        background-color: #fff;
        border-radius: 8px;
        box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
    }

    .add-book-btn {
        margin-top: 20px;
        text-align: center;
    }

    .add-book-btn a {
        background-color: #28a745;
        color: white;
        padding: 10px 20px;
        border-radius: 5px;
        text-decoration: none;
    }

    .add-book-btn a:hover {
        background-color: #218838;
    }
</style>
</head>
<body>
<div class="content-container">
    <h3><%=request.getAttribute("msg") %></h3>
    <jsp:include page="AddBook.html"/>
</div>
</body>
</html>
