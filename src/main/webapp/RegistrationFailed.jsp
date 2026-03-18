<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registration Status</title>
    <style>
        /* Styling for the success message */
        .success-message {
            color: white;            /* Green text color */
            font-size: 24px;         /* Increased font size */
            font-weight: bold;       /* Bold text */
            margin-bottom: 20px;     /* Space below the message */
            text-align: center;      /* Center the message */
        }
    </style>
</head>
<body>
    <div>
        <!-- Display the message passed from the servlet with the success-message class applied -->
        <div class="success-message">
            <%= request.getAttribute("msg") %>
        </div>
        <!-- Include the Admin Login form here -->
        <jsp:include page="AdminLogin.html"/>
    </div>
</body>
</html>
