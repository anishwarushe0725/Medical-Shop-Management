<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>
<html>
<head>
    <title>Pending Payments</title>
    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">
<h2>Pending Payments for Month: <%= request.getAttribute("month") %></h2>
<h3>Filter by Month</h3>
<form method="get" action="pendingPayment">
    <label>Select Month:</label>
    <input type="month" name="month" 
           value="<%= request.getAttribute("month") != null ? request.getAttribute("month") : "" %>" required>
    <button type="submit">View</button>
</form>
<br>
<hr>
<br>

<table border="1" cellpadding="5">
<tr>
    <th>Distributor</th>
    <th>Type</th>
    <th>Total Pending</th>
    <th>Latest Transaction Date</th>
</tr>
<%
List<Map<String,Object>> distributors = (List<Map<String,Object>>) request.getAttribute("distributors");
if(distributors != null){
    for(Map<String,Object> d : distributors){
%>
<tr style="cursor:pointer" 
    onclick="window.location.href='pendingPaymentDetails?distributorId=<%= d.get("id") %>&month=<%= request.getAttribute("month") %>'">
    <td><%= d.get("name") %></td>
    <td><%= d.get("type") %></td>
    <td><%= d.get("pending") %></td>
    <td><%= d.get("lastDate") %></td>
</tr>

<%
    }
}
%>
</table>

<h3 style="color:red">Total Pending: <%= request.getAttribute("totalPending") %></h3>

</div>
</body>
</html>
