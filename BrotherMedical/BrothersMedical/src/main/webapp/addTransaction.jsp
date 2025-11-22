<%@ page session="true" %>
<%
    String user = (String) session.getAttribute("user");
    if(user == null){
        response.sendRedirect("login.jsp");
        return;
    }
%>
<%
    String distributorId = request.getParameter("distributorId");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Transaction</title>
    <link rel="stylesheet" href="CSS/style.css">
    <!-- <style>
        .container { width: 50%; margin: auto; margin-top: 50px; background: white; padding: 20px; border-radius: 8px; box-shadow: 2px 2px 10px rgba(0,0,0,0.1); }
        input, button { width: 100%; padding: 10px; margin: 8px 0; border-radius: 4px; border: 1px solid #ccc; }
        button { background-color: #28a745; color: white; border: none; cursor: pointer; }
        button:hover { background-color: #218838; } -->
    </style>
    <script src="js/main.js"></script>
    
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container">
    <h2>Add Transaction for Distributor ID: <%= distributorId %></h2>
    <form method="post" action="addTransaction">
        <input type="hidden" name="distributorId" value="<%= distributorId %>">
        
        <label>Debit Amount (Distributor Bill Amount)</label>
        <input type="number" step="0.01" name="debit" placeholder="Enter debit amount">
        <label>Credit Amount (Paid Amount)</label>
        <input type="number" step="0.01" name="credit" placeholder="Enter credit amount">
        <label>Date</label>
        <input type="date" name="txnDate" id="txnDate">
        <button type="submit">Submit Transaction</button>
    </form>
</div>

<script>
    // Set default date to today if empty
    const dateInput = document.getElementById('txnDate');
    const today = new Date().toISOString().split('T')[0];
    if(!dateInput.value) dateInput.value = today;
</script>
</body>
</html>
