<%@ page language="java" contentType="text/html; charset=UTF-8" 
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Book Purchase Details</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f4f4;
        margin: 0;
        padding: 0;
        color: #333;
    }

    h2 {
        text-align: center;
        padding: 20px;
        background-color: #4CAF50;
        color: white;
        margin: 0;
    }

    .container {
        display: grid;
        grid-template-columns: 1fr;
        gap: 20px;
        max-width: 800px;
        margin: 30px auto;
        padding: 20px;
        background-color: white;
        border-radius: 8px;
        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    }

    .item {
        padding: 15px;
        border: 1px solid #ddd;
        border-radius: 8px;
        background-color: #fafafa;
        box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    }

    .item h3 {
        text-align: center;
        color: #4CAF50;
    }

    .item p {
        font-size: 16px;
        margin: 8px 0;
    }

    .item strong {
        color: #555;
    }
</style>
</head>
<body>
    <h2>Book Purchase Details</h2>
    
    <div class="container">
        <!-- Directly print the Message -->
        <p style="font-size: 20px; font-weight: bold; color: #333; text-align: center;">
            <%= request.getAttribute("msg") %>
        </p>

        <% 
        // Retrieving the BookPurchaseBean object from the request attribute
        BookPerchaseBean bpb = (BookPerchaseBean) request.getAttribute("bb");
        
        if (bpb != null) {
        %>
        <!-- Book Purchase Bean Details Section -->
        <div class="item">
            <h3>Book Purchase Bean Details</h3>
            <p><strong>BookID:</strong> <%= bpb.getBookId() %></p>
            <p><strong>BookName:</strong> <%= bpb.getBookName() %></p>
            <p><strong>Author:</strong> <%= bpb.getAuthorName() %></p>
            <p><strong>Price:</strong> <%= bpb.getBooKPrice() %></p>
            <p><strong>Quantity:</strong> <%= bpb.getQty() %></p>
            <p><strong>TotalBill:</strong> <%= bpb.getTotalBill() %></p>
        </div>
        <% 
        }
        %>
        <a href="viewallbook">Purchase Another Book</a>
        <a href="home.html">Go Back</a>
    </div>
</body>
</html>
