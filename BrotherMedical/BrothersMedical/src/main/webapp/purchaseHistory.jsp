<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>
<html>
<head>
    <title>Purchase History</title>
    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>
<jsp:include page="navbar.jsp" />

<div class="container">
    <h2>Purchase History for <%= request.getAttribute("distributorName") %>
        (<%= request.getAttribute("distributorType") %>)
        - <%= request.getAttribute("month") %></h2>

    <table border="1">
        <tr><th>Date</th><th>Amount</th></tr>
        <%
        List<Map<String,Object>> transactions = 
            (List<Map<String,Object>>) request.getAttribute("transactions");
        if (transactions != null && !transactions.isEmpty()) {
            for (Map<String,Object> row : transactions) {
        %>
        <tr>
            <td><%= row.get("date") %></td>
            <td><%= row.get("amount") %></td>
        </tr>
        <%
            }
        } else {
        %>
        <tr><td colspan="2">No transactions found</td></tr>
        <% } %>
    </table>

    <h3 style="margin-top:20px;">
        <a href="totalBusiness?month=<%= request.getAttribute("month") %>" 
           style="color:#3b82f6; text-decoration:none;">⬅ Back to Total Business</a>
    </h3>
</div>
</body>
</html>
