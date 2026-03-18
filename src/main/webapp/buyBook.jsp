<%@ page import="test.BookBean" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Purchase Result</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            color: #333;
            margin: 0;
            padding: 0;
        }

        h2 {
            text-align: center;
            margin-top: 20px;
            color: #4CAF50;
        }

        .container {
            width: 60%;
            margin: 20px auto;
            background-color: #fff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
        }

        .form-group {
            margin-bottom: 15px;
        }

        .form-group label {
            font-size: 16px;
            font-weight: bold;
            display: block;
        }

        .form-group input {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            font-size: 16px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
        }

        .form-group input[type="submit"] {
            background-color: #4CAF50;
            color: white;
            border: none;
            cursor: pointer;
        }

        .form-group input[type="submit"]:hover {
            background-color: #45a049;
        }

        .back-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            font-size: 16px;
            text-decoration: none;
            color: #4CAF50;
        }

        .back-link:hover {
            text-decoration: underline;
        }

        .book-details {
            text-align: center;
            margin-top: 20px;
        }

        .book-details p {
            font-size: 18px;
        }
    </style>
</head>
<body>
    <h2>Book Purchase</h2>

    <% 
        BookBean bb = (BookBean) request.getAttribute("bbean");
        if (bb != null) {
    %>
    <div class="container">
        <div class="book-details">
            <p><strong>Book ID:</strong> <%= bb.getBookId() %></p>
            <p><strong>Book Name:</strong> <%= bb.getBookName() %></p>
            <p><strong>Author Name:</strong> <%= bb.getAuthorName() %></p>
            <p><strong>Price:</strong> $<%= bb.getBookPrice() %></p>
            <p><strong>Quantity Available:</strong> <%= bb.getBookQty() %></p>
        </div>

        <form action="buy" method="post">
            <div class="form-group">
                <label for="bookid">Book ID:</label>
                <input type="text" name="bookid" value="<%= bb.getBookId() %>" readonly>
            </div>
            <div class="form-group">
                <label for="bookname">Book Name:</label>
                <input type="text" name="bookname" value="<%= bb.getBookName() %>" readonly>
            </div>
            <div class="form-group">
                <label for="bookAuthorName">Author Name:</label>
                <input type="text" name="bookAuthorName" value="<%= bb.getAuthorName() %>" readonly>
            </div>
            <div class="form-group">
                <label for="bookPrice">Price:</label>
                <input type="text" name="bookPrice" value="<%= bb.getBookPrice() %>" readonly>
            </div>
            <div class="form-group">
                <label for="bookqty">Quantity:</label>
                <input type="text" name="bookqty" value="<%= bb.getBookQty() %>" required>
            </div>
            <div class="form-group">
                <input type="submit" value="Purchase">
            </div>
        </form>

        <a href="CustomerLoginSuccess.jsp" class="back-link">Back to Book List</a>
    </div>
    <% 
        } else {
    %>
        <div class="container">
            <p>Book details are not available. Please try again later.</p>
        </div>
    <% } %>
</body>
</html>
