<%@ page session="true" %>
<%
    String user = (String) session.getAttribute("user");
    if(user == null){
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Medical Distributor - Dashboard</title>
    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

<!-- Navbar -->
<jsp:include page="navbar.jsp" />

    
<!-- Main Content -->
<div class="container" style="font-family: Arial, sans-serif; background-color:#f9f9f9; padding:20px;">

    <!-- Header -->
    <header style="
        background: linear-gradient(90deg, #085aa1, #58f7ff);
        color:white; padding:15px; text-align:center; border-radius:10px; font-size:20px; font-weight:bold; box-shadow:0 4px 6px rgba(0,0,0,0.2);">
        <div class="welcome">Welcome to Shree Sadguru Medical, <%= user %>!</div>
    </header>

    <!-- Home Section Cards -->
    <div class="section" id="home-section" style="background:white; margin:20px 0; padding:20px; border-radius:12px; box-shadow:0 4px 8px rgba(0,0,0,0.1);">
        <h3 style="color:#333; margin-bottom:10px;">Home</h3>
        <p style="color:#555;">Quick links to all sections of the dashboard.</p>
    </div>

    <!-- Add Distributor -->
    <a href="addDistributor.jsp" style="text-decoration:none; color:inherit;">
        <div class="section" style="background:white; margin:20px 0; padding:20px; border-radius:12px; box-shadow:0 4px 8px rgba(0,0,0,0.1);">
            <h3 style="color:#007bff;">Add Distributor</h3>
            <p style="color:#555;">Add a new distributor to the system.</p>
        </div>
    </a>

    <!-- Show Distributor (All Types) -->
   

    <!-- Pending Payment -->
    <a href="pendingPayment" style="text-decoration:none; color:inherit;">
        <div class="section" style="background:white; margin:20px 0; padding:20px; border-radius:12px; box-shadow:0 4px 8px rgba(0,0,0,0.1);">
            <h3 style="color:#dc3545;">Pending Payment</h3>
            <p style="color:#555;">View pending payments for distributors.</p>
        </div>
    </a>

   
    <a href="#" style="text-decoration:none; color:inherit;">
        <div class="section" style="background:white; margin:20px 0; padding:20px; border-radius:12px; box-shadow:0 4px 8px rgba(0,0,0,0.1);">
            <h3 style="color:#ff9800;">Savings</h3>
            <p style="color:#555;">Add saving funds to Banks.</p>
        </div>
    </a>

    <!-- Other Expenses -->
    <a href="other.jsp" style="text-decoration:none; color:inherit;">
        <div class="section" style="background:white; margin:20px 0; padding:20px; border-radius:12px; box-shadow:0 4px 8px rgba(0,0,0,0.1);">
            <h3 style="color:#6c757d;">Other Expenses</h3>
            <p style="color:#555;">Record other business expenses.</p>
        </div>
    </a>

    <!-- Today's Business -->
    <a href="todaysBusiness" style="text-decoration:none; color:inherit;">
        <div class="section" style="background:white; margin:20px 0; padding:20px; border-radius:12px; box-shadow:0 4px 8px rgba(0,0,0,0.1);">
            <h3 style="color:#17a2b8;">Today's Business</h3>
            <p style="color:#555;">Record today's earnings.</p>
        </div>
    </a>

    <!-- Total Business -->
    <a href="totalBusiness" style="text-decoration:none; color:inherit;">
        <div class="section" style="background:white; margin:20px 0; padding:20px; border-radius:12px; box-shadow:0 4px 8px rgba(0,0,0,0.1);">
            <h3 style="color:#6f42c1;">Total Business</h3>
            <p style="color:#555;">View monthly business summary.</p>
        </div>
    </a>

</div>
<!-- Footer -->
<footer style="background:linear-gradient(90deg,#205aa5,#000c24); color:white; padding:30px 20px; text-align:center; font-family:Arial, sans-serif; margin-top:50px; border-radius:10px 10px 0 0;">
    <div style="max-width:1000px; margin:0 auto;">
        <p style="margin:5px 0; font-size:16px;">&copy; <%= java.time.Year.now() %> Shree Sadguru Medical. All Rights Reserved.</p>
        <p style="margin:5px 0; font-size:14px;">
            Designed & Maintained by <strong>Sumit Warushe</strong>
        </p>
        +91 8007692928
        
        <div style="margin-top:10px;">
            <a href="https://www.facebook.com" target="_blank" style="color:white; margin:0 10px; text-decoration:none;">Facebook</a> |
            <a href="https://www.google.com/" style="color:white; margin:0 10px; text-decoration:none;">Google</a> |
            <a href="https://www.linkedin.com/in/anish-warushe-59aa342ab" style="color:white; margin:0 10px; text-decoration:none;">LinkedIn</a>
        </div>
    </div>
</footer>


</body>
</html>
