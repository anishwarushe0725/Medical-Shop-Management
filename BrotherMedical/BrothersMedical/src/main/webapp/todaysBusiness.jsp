<%@ page session="true" %>
<%@ page session="true" import="java.util.List, com.medical.model.DailyBusiness" %>
<%
    String user = (String) session.getAttribute("user");
    if(user == null){
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Today's Business</title>
    <link rel="stylesheet" href="CSS/style.css">
    <script src="js/main.js"></script>
    
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">
    <h2>Today's Business</h2>

    <!-- Form to add today's/past business -->
    <form method="post" action="todaysBusiness">
        <label>Date:</label>
        <input type="date" name="biz_date" 
               max="<%= new java.sql.Date(System.currentTimeMillis()) %>" 
               value="<%= request.getParameter("biz_date") != null ? request.getParameter("biz_date") : new java.sql.Date(System.currentTimeMillis()) %>" 
               required /><br><br>

        <label>Amount:</label>
        <input type="number" step="0.01" name="amount" required /><br><br>

        <button value="submit">Submit</button>
    </form>

    <hr>

    <!-- Form to filter/sort by month -->
    <form method="get" action="todaysBusiness">
        <label>Select Month:</label>
        <input type="month" name="month" value="<%= request.getParameter("month") != null ? request.getParameter("month") : "" %>" required>
        <button type="submit">View</button>
    </form>

    <br>

<%
    // Display month-wise business if available
    List<com.medical.model.DailyBusiness> monthData = (List<com.medical.model.DailyBusiness>) request.getAttribute("monthData");
    if(monthData != null && !monthData.isEmpty()){
%>
    <h3>Business for Month: <%= request.getAttribute("selectedMonth") %></h3>
    <table border="1">
        <tr>
            <th>Date</th>
            <th>Amount</th>
        </tr>
        <%
            for(com.medical.model.DailyBusiness db : monthData){
        %>
        <tr>
            <td><%= db.getBizDate() %></td>
            <td><%= db.getAmount() %></td>
        </tr>
        <% } %>
    </table>
<% } %>
</div>



</body>
</html>
