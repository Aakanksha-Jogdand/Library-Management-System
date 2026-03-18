<%@page import="java.util.List"%>
<%@page import="test.ViewAllBookBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Book List</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            line-height: 1.6;
            background-image: url("https://tse4.mm.bing.net/th?id=OIP.xV3Cy3PRUyR5-vVvGs2lEwHaEK&pid=Api&P=0&h=180");
            background-repeat: no-repeat;
            background-size: cover;
        }
        table {
            background-color:white;
            width: 80%;
            border-collapse: collapse;
            margin-left:200px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: center;
        }
        th {
            background-color: black;
            color: white;
        }
        tr:nth-child(even) {
            background-color: #f2f2f2;
        }
        tr:hover {
            background-color: #ddd;
        }
        /* Search input styling */
        .search-bar {
            text-align: center;
            margin-bottom: 20px;
        }
        .search-bar input {
            padding: 10px;
            width: 300px;
            border-radius: 5px;
            border: 1px solid #ccc;
        }
    </style>
</head>
<body>

<h2 style="text-align:center; color:white; font-size:30px">Book List</h2>

<!-- Search Bar for Book Name -->
<div class="search-bar">
    <input 
        type="text" 
        id="searchInput" 
        placeholder="Search for a book by name..." 
        onkeyup="filterBooks()"
    >
</div>

<%
    List<ViewAllBookBean> list = (List<ViewAllBookBean>) request.getAttribute("list");
%>

<!-- Table displaying the list of books -->
<table id="bookTable">
    <thead>
        <tr>
            <th>Book ID</th>
            <th>Book Name</th>
            <th>Author Name</th>
            <th>Price</th>
            <th>Quantity</th>
            <th>Buy</th>
        </tr>
    </thead>
    <tbody>
        <%
            if (list != null && !list.isEmpty()) {
                for (ViewAllBookBean vab : list) {
        %>
        <tr class="bookRow">
            <td><%= vab.getBookId() %></td>
            <td><%= vab.getBookName() %></td>
            <td><%= vab.getBookAuthorName() %></td>
            <td><%= vab.getBookPrice() %></td>
            <td><%= vab.getBookQty() %></td>
            <td><a href="buyBook?bookId=<%= vab.getBookId() %>" style="color:blue; text-decoration:none;">Buy</a></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="6" style="text-align:center;">No books available.</td>
        </tr>
        <%
            }
        %>
    </tbody>
</table>

<script>
    function filterBooks() {
        var input = document.getElementById('searchInput'); // Get the search input
        var filter = input.value.toLowerCase(); // Convert to lowercase for case-insensitive comparison
        var table = document.getElementById('bookTable');
        var rows = table.getElementsByTagName('tr'); // Get all rows in the table

        // Loop through all rows (skip the first row which is header)
        for (var i = 1; i < rows.length; i++) {
            var cells = rows[i].getElementsByTagName('td');
            var bookNameCell = cells[1]; // The second cell contains the book name
            
            // If the book name cell exists
            if (bookNameCell) {
                var bookName = bookNameCell.textContent || bookNameCell.innerText;
                
                // Check if the book name matches the search input
                if (bookName.toLowerCase().indexOf(filter) > -1) {
                    rows[i].style.display = ''; // Show row
                } else {
                    rows[i].style.display = 'none'; // Hide row
                }
            }
        }
    }
</script>

</body>
</html>
