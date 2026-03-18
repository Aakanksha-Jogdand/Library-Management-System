<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
    .message {
        color: red;
        text-align: center;
        font-size: 20px;
        padding: 20px;
        width: 100%;
        position: absolute;
        top: 0;
    }
    body {
        margin-top: 60px; /* To give space for the message */
        font-family: Arial, sans-serif;
    }
</style>
</head>
<body>
    <div class="message">
        Sorry Dear Customer Your Login Was Failed.
    </div>

    <jsp:include page="CustomerLogin.html"/>
</body>
</html>
