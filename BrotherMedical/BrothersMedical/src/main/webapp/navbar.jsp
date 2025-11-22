<%@ page session="true" %>
<%
    String user = (String) session.getAttribute("user");
    if(user == null){
        response.sendRedirect("login.jsp");
        return;
    }
%>



<html>
<head>
   
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
</head>
<body>
<div class="navbar" style="background:linear-gradient(90deg, #000c24, #205aa5)">
    <div class="nav-left">
        <a href="index.jsp">Home</a>
        <a href="addDistributor.jsp">Add Distributor</a>

        <div class="dropdown">
            <a href="#">Show Distributor</a>
            <div class="dropdown-content">
                <a href="showDistributor.jsp?type=human">Human</a>
                <a href="showDistributor.jsp?type=veterinary">Veterinary</a>
                <a href="showDistributor.jsp?type=confection">Confection</a>
                <a href="showDistributor.jsp?type=water">Water</a>
            </div>
        </div>

        <a href="pendingPayment">Pending Payment</a>
        <a href="todaysBusiness">Today's Business</a>
        <a href="saving">Savings</a>
        <a href="other.jsp">Other Expenses</a>
        <a href="totalBusiness">Total Business</a>
        
    </div>

    <div class="nav-right" style="padding-left:250px">
        <a href="logout">Logout (<%= user %>)</a>
    </div>
</div>
