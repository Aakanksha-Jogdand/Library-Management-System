<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login Failed</title>
    <style>
        body {
            background-image: url("https://tse4.mm.bing.net/th?id=OIP.hx7NCn6SrpI2aGaNbFMMtQHaE7&pid=Api&P=0&h=180");
            background-repeat: no-repeat;
            background-size: cover;
        }
        /* Basic Reset */
        body, h1, p {
            margin: 0;
            padding: 0;
        }

        /* Body styles */
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            color: #333;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        /* Container for the error message */
        .container {
            background-color: #fff;
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 30px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
            text-align: center;
            max-width: 400px;
            width: 100%;
        }

        /* Title styling */
        h1 {
            color: #d9534f;
            font-size: 24px;
            margin-bottom: 20px;
        }

        /* Red message styling */
        .error-message {
            color: red;
            font-size: 16px;
            line-height: 1.5;
            margin-bottom: 20px;
        }

        /* Button to go back or retry login */
        .btn {
            background-color: #007bff;
            color: #fff;
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            text-decoration: none;
        }

        .btn:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Login Failed</h1>
        <% 
            // Retrieve the AdminBean from the session
            AdminBean ab = (AdminBean) session.getAttribute("abean");
            
            // Check if the session attribute is null
            if (ab != null) {
                out.println("<p class='error-message'>Sorry, " + ab.getAdminFName() + ". Your login failed.</p>");
            } else {
                out.println("<p class='error-message'>Sorry, your login failed. Admin details not found.</p>");
            }
        %>
        <jsp:include page="CustomerLogin.html"/>
    </div>
</body>
</html>
