<%@ page import="java.util.*" %>
<html>
<head>
    <title>Bank Transaction History</title>
    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">
    <h2>Transaction History for <%= request.getAttribute("bankName") %> (<%= request.getAttribute("month") %>)</h2>

    <table border="1">
        <tr><th>Date</th><th>Amount</th></tr>
        <%
        List<Map<String,Object>> history = (List<Map<String,Object>>) request.getAttribute("history");
        if (history != null) {
            for (Map<String,Object> row : history) {
        %>
        <tr>
            <td><%= row.get("date") %></td>
            <td><%= row.get("amount") %></td>
        </tr>
        <% }} %>
    </table>

    <h3><a href="totalBusiness?month=<%= request.getAttribute("month") %>">Back to Total Business</a></h3>
</div>
</body>
</html>
