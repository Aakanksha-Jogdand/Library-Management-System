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
        
        /* Style for buttons */
        button {
            background-color: blue;
            color: white;
            border: none;
            padding: 10px 20px;
            text-align: center;
            text-decoration: none;
            font-size: 16px;
            cursor: pointer;
            margin: 10px;
            border-radius: 10px;
        }

        button a {
            color: white;
            text-decoration: none; /* Remove text decoration */
        }

        button:hover {
            background-color: darkblue;
        }
        
        /* Style for logout link */
        a.logout {
            text-align: left;
            color: white;
            text-decoration: none;
        }

        a.logout:hover {
            text-decoration: none;
        }

        /* Search bar styling */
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

    if (list != null && !list.isEmpty()) {
%>
    <table id="bookTable">
        <thead>
            <tr>
                <th>Book ID</th>
                <th>Book Name</th>
                <th>Author Name</th>
                <th>Price</th>
                <th>Quantity</th>
            </tr>
        </thead>
        <tbody>
            <%
                for (ViewAllBookBean vab : list) {
            %>
            <tr class="bookRow">
                <td><%= vab.getBookId() %></td>
                <td><%= vab.getBookName() %></td>
                <td><%= vab.getBookAuthorName() %></td>
                <td><%= vab.getBookPrice() %></td>
                <td><%= vab.getBookQty() %></td>
            </tr>
            <%
                }
            %>
        </tbody>
        <tfooter>
        <tr>
        <td colspan="6">
        <button><a href="DeleteBook.html">Delete</a></button>
           <button><a href="logout">Logout</a></button> 
            <button><a href="AddBook.html">Add Book</a></button>
        </td> <!-- Updated colspan to 6 -->
        </tr>
        </tfooter>
    </table>
<%
    } else {
%>
    <p>No books available.</p>
<%
    }
%>

<script>
    function filterBooks() {
        var input = document.getElementById('searchInput'); // Get the search input element
        var filter = input.value.toLowerCase(); // Convert the input to lowercase for case-insensitive matching
        var table = document.getElementById('bookTable'); // Get the table element
        var rows = table.getElementsByTagName('tr'); // Get all rows in the table

        // Loop through all rows (skip the header row)
        for (var i = 1; i < rows.length; i++) {
            var cells = rows[i].getElementsByTagName('td');
            var bookNameCell = cells[1]; // Book name is in the second column (index 1)

            // If the book name cell exists
            if (bookNameCell) {
                var bookName = bookNameCell.textContent || bookNameCell.innerText;
                
                // If the book name contains the search term, display the row, otherwise hide it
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
