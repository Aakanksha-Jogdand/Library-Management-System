<%@ page language="java" contentType="text/html; charset=UTF-8" 
    pageEncoding="UTF-8" import="test.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <style>
        /* Reset some styles */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            background-image: url("https://tse1.mm.bing.net/th?id=OIP.79NabYQZUwYKDEsQ92PwjAHaEK&pid=Api&P=0&h=180");
            background-repeat: no-repeat;
            background-size: cover;
            font-family: 'Roboto', sans-serif;
            color: #333;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            flex-direction: column;
        }

        header {
            background-color: green;
            color: white;
            padding: 10px;
            width: 100%;
            text-align: center;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
            position: fixed;
            top: 0;
            left: 0;
            z-index: 1000;
        }

        .content {
            margin-top: 100px;
            padding: 30px;
            background: #fff;
            border-radius: 10px;
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
            width: 100%;
            max-width: 900px;
            text-align: center;
            font-size: 18px;
        }

        .welcome-message {
            font-size: 26px;
            font-weight: 500;
            margin-bottom: 20px;
            color: #2D3A4B;
        }

        .links {
            display: flex;
            gap: 20px;  /* Creates space between the links */
            margin-top: 30px;
            justify-content: center;  /* Ensures the items are centered horizontally */
        }

        .links a {
            text-decoration: none;
            color: #fff;
            background-color: #4CAF50;
            padding: 15px 30px;
            border-radius: 5px;
            font-size: 18px;
            font-weight: 600;
            text-align: center;
            transition: background-color 0.3s ease, transform 0.2s ease-in-out;
        }

        .links a:hover {
            background-color: #45a049;
            transform: translateY(-4px);
        }

        .links a:active {
            background-color: #388e3c;
            transform: translateY(0);
        }

        /* Responsive Design */
        @media (max-width: 768px) {
            .links {
                flex-direction: column;  /* Stack the links vertically on smaller screens */
                align-items: center;
            }

            .links a {
                width: 80%;
                padding: 12px;
            }

            .content {
                margin-top: 50px;
                padding: 20px;
                width: 100%;
            }
        }
    </style>
</head>
<body>
    <header>
        <h1>Admin Dashboard</h1>
    </header>
    <div class="content">
        <% 
            AdminBean ab = (AdminBean) session.getAttribute("abean");
            out.println("<p class='welcome-message'>Welcome Admin: " + ab.getAdminFName() + "</p>");
        %>
        <div class="links">
            <a href="AddBook.html">Add Book</a>
            <a href="DeleteBook.html">Delete Book</a>
            <a href="UpdateBook.html">Update Book</a>
            <a href="AdminViewAll">View All Books</a>
            <a href="logout">Logout</a>
        </div>
    </div>
</body>
</html>
