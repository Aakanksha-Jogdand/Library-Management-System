<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Insert title here</title>

    <!-- Internal CSS for styling -->
    <style>
        /* General Body Styling */
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f9;
            margin: 0;
            padding: 0;
        }

        /* Styling the message (msg) */
        h3 {
            color: #333;
            text-align: center;
            padding: 20px;
            background-color: #e0e0e0;
            border-radius: 5px;
             /* Ensure space between top of the page and message */
        }

        /* Style for the included HTML content */
        .content {
            padding: 20px;
            background-color: #ffffff;
            border-radius: 8px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
        }

        /* Style for any links inside included HTML */
        .content a {
            color: #3498db;
            text-decoration: none;
            font-weight: bold;
        }

        .content a:hover {
            text-decoration: underline;
        }

        /* Prevent the content from being side by side */
        .content-wrapper {
            display: block;
        }
    </style>

</head>
<body>
    <div class="content-wrapper">
        <div class="content">
        <h3><%= request.getAttribute("msg") != null ? request.getAttribute("msg") : "" %></h3>
        
            <jsp:include page="UpdateBook.html" />
        </div>
    </div>

</body>
</html>
