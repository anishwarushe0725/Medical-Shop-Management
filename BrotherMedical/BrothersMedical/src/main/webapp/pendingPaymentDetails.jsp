<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
    <link rel="stylesheet" href="CSS/style.css">

</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">
<h2>Transactions for Distributor - Month: <%= request.getAttribute("month") %></h2>

<table border="1" cellpadding="5">
<tr>
    <th>Date</th>
    <th>Debit</th>
    <th>Credit</th>
    <th>Balance</th>
</tr>
<%
List<Map<String,Object>> transactions = (List<Map<String,Object>>) request.getAttribute("transactions");
if(transactions != null){
    for(Map<String,Object> t : transactions){
%>
<tr>
    <td><%= t.get("txn_date") %></td>
    <td><%= t.get("debit_amount") %></td>
    <td><%= t.get("credit_amount") %></td>
    <td><%= t.get("balance") %></td>
</tr>
<%
    }
}
%>
</table>

<h3 style="color:red;">Total Pending: <%= request.getAttribute("totalPending") %></h3>

<h3 style="background: #e1f9ff;
    color: blue ;
    padding: 12px 16px;
    border-radius: 6px;
    border-left: 4px solid #2563eb;
    display: inline-block;
    margin-top: 15px;
    margin-left: 13px;"><a style="text-decoration: none;" href="pendingPayment?month=<%= request.getAttribute("month") %>">Back to Distributor List</a></h3>
</div>
</body>
</html>