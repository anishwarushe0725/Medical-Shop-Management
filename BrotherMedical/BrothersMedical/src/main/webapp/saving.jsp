<%@ page import="java.util.*" %>
<html>
<head>
    <title>Savings</title>
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
    <style type="text/css">
    	/* Table styling */
/* Table styling */
table {
    width: 80%;
    border-collapse: collapse;
    margin: 20px 0;
    background: #fff;
    box-shadow: 0 2px 6px rgba(0,0,0,0.1);
}

table th, table td {
    padding: 12px;
    text-align: center;
    border: 1px solid #ddd;
    vertical-align: middle;
}

table th {
    background: #f7fafd;
    font-weight: bold;
}

/* Inline form inside table */
table td form {
    display: inline-flex;
    align-items: center;
    gap: 6px;
    margin: 0;
    padding: 0;
}

table td form input[type="number"] {
    width: 90px;
    padding: 5px 8px;
    font-size: 13px;
    border: 1px solid #ccc;
    border-radius: 4px;
}

table td form input[type="date"] {
    padding: 5px 8px;
    font-size: 13px;
    border: 1px solid #ccc;
    border-radius: 4px;
}

table td form button {
    background-color: #3b82f6;
    color: white;
    padding: 5px 10px;
    border: none;
    border-radius: 4px;
    cursor: pointer;
    font-size: 13px;
    transition: 0.2s;
}

table td form button:hover {
    background-color: #2563eb;
}

  	
    </style>
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">

	<h2>Savings</h2>

<!-- Form to add NEW bank -->
<h3>Add New Bank</h3>
<form method="post" action="saving">
    <input type="hidden" name="action" value="newBank">
    <label>Bank Name:</label>
    <input type="text" name="bankName" required>
    
    <label>Initial Amount:</label>
    <input type="number" step="0.01" name="amount" required>
    
    <label>Date:</label>
    <input type="date" name="savedDate" 
    		   max="<%= new java.sql.Date(System.currentTimeMillis()) %>" 
               value="<%= request.getParameter("savedDate") != null ? request.getParameter("savedDate") : new java.sql.Date(System.currentTimeMillis()) %>" 
               required>
    
    <button type="submit">Add Bank</button>
</form>

<br>

<h3>Existing Bank Savings</h3>
<table border="1">
<tr>
    <th>Bank Name</th>
    <th>Total Amount</th>
    <th>Add More</th>
</tr>
<%
    Map<String, Double> bankSavings = (Map<String, Double>) request.getAttribute("bankSavings");
    double grandTotal = 0.0;
    if (bankSavings != null) {
        for (Map.Entry<String, Double> entry : bankSavings.entrySet()) {
            grandTotal += entry.getValue();
%>
<tr>
    <td><%= entry.getKey() %></td>
    <td><%= entry.getValue() %></td>
    <td>
        <!-- Inline form to add amount to this bank -->
        <form method="post" action="saving" style="display:inline;border:none">
            <input type="hidden" name="action" value="addAmount">
            <input type="hidden" name="bankName" value="<%= entry.getKey() %>">
            <input type="number" step="0.01" name="amount" required>
            <input type="date" name="savedDate" required style="width:25%"
            	   max="<%= new java.sql.Date(System.currentTimeMillis()) %>" 
               	   value="<%= request.getParameter("savedDate") != null ? request.getParameter("savedDate") : new java.sql.Date(System.currentTimeMillis()) %>" 
               	   required>
            <button type="submit">Add</button>
        </form>
    </td>
</tr>
<%
        }
    }
%>
</table>

<h3>Total Savings (All Banks): <%= grandTotal %></h3>

</div>


</body>
</html>
