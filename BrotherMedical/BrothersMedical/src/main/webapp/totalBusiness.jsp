<%@ page import="java.util.*" %>
<html>
<head>
    <title>Total Business</title>
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">
<h2>Total Business</h2>

<!-- Form to filter by month -->
<form method="get" action="totalBusiness">
    <label>Select Month:</label>
    <input type="month" name="month" 
           value="<%= request.getParameter("month") != null ? request.getParameter("month") : request.getAttribute("selectedMonth") %>" required>
    <button type="submit">View</button>
</form>

<br>
<hr>
<br>
<h3>Daily Business</h3>
<table border="1">
<tr><th>Date</th><th>Amount</th></tr>
<%
List<Map<String,Object>> dailyBusiness = (List<Map<String,Object>>) request.getAttribute("dailyBusiness");
if(dailyBusiness != null){
    for(Map<String,Object> row : dailyBusiness){
%>
<tr>
    <td><%= row.get("date") %></td>
    <td><%= row.get("amount") %></td>
</tr>
<%
    }
}
%>
</table>
<h3 style="background: #e1f9ff;
    color: #3b5eff ;
    padding: 12px 16px;
    border-radius: 6px;
    border-left: 4px solid #2563eb;
    display: inline-block;
    margin-top: 15px;
    margin-left: 13px;
    display:flex">Total Daily Business: <%= request.getAttribute("totalDailyBusiness") %></h4>
<br>
<hr>
<br>
<!-- Purchases -->
<h3>Monthly Purchases</h3>
<table border="1">
<tr>
    <th>Distributor Name</th>
    <th>Distributor Type</th>
    <th>Total Purchase</th>
</tr>
<%
List<Map<String,Object>> purchases = (List<Map<String,Object>>) request.getAttribute("purchases");
if (purchases != null) {
    for (Map<String,Object> row : purchases) {
%>
<tr style="cursor:pointer"
    onclick="window.location.href='purchaseHistory?distributorId=<%= row.get("id") %>&month=<%= request.getAttribute("selectedMonth") %>'">
    <td><%= row.get("distributorName") %></td>
    <td><%= row.get("distributorType") %></td>
    <td><%= row.get("amount") %></td>
</tr>
<%
    }
}
%>
</table>
<h3 style="color:red;display:flex">Total Purchase: <%= request.getAttribute("totalPurchase") %></h3>
<br>
<hr>
<br>
<h3>Other Expenses</h3>
<table border="1">
<tr><th>Date</th><th>Spend Where</th><th>Amount</th></tr>
<%
List<Map<String,Object>> spends = (List<Map<String,Object>>) request.getAttribute("spends");
if(spends != null){
    for(Map<String,Object> row : spends){
%>
<tr>
    <td><%= row.get("date") %></td>
    <td><%= row.get("spendWhere") %></td>
    <td><%= row.get("amount") %></td>
</tr>
<%
    }
}
%>
</table>
<h3 style="color:red;display:flex;">Total Spend: <%= request.getAttribute("totalSpendAmount") %></h4>
<br>
<hr>
<br>
<!-- Savings -->
<h3>Savings</h3>
<table border="1">
<tr>
    <th>Bank Name</th>
    <th>Total Amount</th>
</tr>
<%
List<Map<String,Object>> savings = (List<Map<String,Object>>) request.getAttribute("savings");
if (savings != null) {
    for (Map<String,Object> row : savings) {
%>
<tr style="cursor:pointer"
    onclick="window.location.href='bankHistory?bankName=<%= row.get("bankName") %>&month=<%= request.getAttribute("selectedMonth") %>'">
    <td><%= row.get("bankName") %></td>
    <td><%= row.get("amount") %></td>
</tr>
<%
    }
}
%>
</table>
<h3 style="background: #e1f9ff;
    color: #3b5eff;
    padding: 12px 16px;
    border-radius: 6px;
    border-left: 4px solid #2563eb;
    display: inline-block;
    margin-top: 15px;
    margin-left: 13px;
    display:flex;">Total Savings: <%= request.getAttribute("totalSavingAmount") %></h3>
<br>
<hr>
<br>

<h3 style="background: #d4fff1;
    color: #26b787 ;
    padding: 12px 16px;
    border-radius: 6px;
    border-left: 4px solid #10b981;
    display: inline-block;
    margin-top: 15px;
    margin-left: 13px;
    display:flex">Profit for Month: <%= request.getAttribute("totalProfit") %></h3>

</div>
</body>
</html>
