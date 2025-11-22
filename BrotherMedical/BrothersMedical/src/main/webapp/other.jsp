<%@ page session="true" %>
<%@ page import="java.sql.*, java.util.*" %>
<%
    String user = (String) session.getAttribute("user");
    if(user == null){
        response.sendRedirect("login.jsp");
        return;
    }

    // Database connection
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    String url = "jdbc:mysql://localhost:3306/medical_app";
    String dbUser = "root"; // change if needed
    String dbPass = "Pass@123";     // change if needed

    // Handle form submission
    if("POST".equalsIgnoreCase(request.getMethod())){
        String whereSpend = request.getParameter("whereSpend");
        String amount = request.getParameter("amount");
        String spendDate = request.getParameter("spendDate");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, dbUser, dbPass);

            ps = conn.prepareStatement("INSERT INTO other_expenses (user_id, spend_where, amount, spend_date) VALUES (1, ?, ?, ?)");
            ps.setString(1, whereSpend);
            ps.setBigDecimal(2, new java.math.BigDecimal(amount));
            ps.setDate(3, java.sql.Date.valueOf(spendDate));
            ps.executeUpdate();

        } catch(Exception e){ out.println("Error: "+e); }
        finally { if(ps!=null) ps.close(); if(conn!=null) conn.close(); }
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Other Expenses</title>
    <link rel="stylesheet" href="CSS/style.css">
</head>
<body>

<jsp:include page="navbar.jsp" />
<div class="container">

<h2>Other Expenses</h2>

<div class="form-box">
    <form method="post">
        <label>Where You Spend:</label>
        <input type="text" name="whereSpend" required>

        <label>Amount:</label>
        <input type="number" step="0.01" name="amount" required>

        <label>Date:</label>
        <input type="date" name="spendDate" 
        	   max="<%= new java.sql.Date(System.currentTimeMillis()) %>" 
               value="<%= request.getParameter("spendDate") != null ? request.getParameter("spendDate") : new java.sql.Date(System.currentTimeMillis()) %>" 
               required>

        <button type="submit">Submit</button>
    </form>
</div>

<div class="records">
    <form method="get">
        <label>Select Month:</label>
        <input type="month" name="month" value="<%= request.getParameter("month") != null ? request.getParameter("month") : "" %>">
        <button type="submit">Filter</button>
    </form>

    <table>
        <tr>
            <th>Where Spend</th>
            <th>Amount</th>
            <th>Date</th>
        </tr>
        <%
            String month = request.getParameter("month");
            if(month != null && !month.isEmpty()){
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    conn = DriverManager.getConnection(url, dbUser, dbPass);

                    ps = conn.prepareStatement("SELECT spend_where, amount, spend_date FROM other_expenses WHERE DATE_FORMAT(spend_date, '%Y-%m') = ?");
                    ps.setString(1, month);
                    rs = ps.executeQuery();

                    while(rs.next()){
        %>
                        <tr>
                            <td><%= rs.getString("spend_where") %></td>
                            <td><%= rs.getBigDecimal("amount") %></td>
                            <td><%= rs.getDate("spend_date") %></td>
                        </tr>
        <%
                    }
                } catch(Exception e){ out.println("Error: "+e); }
                finally { if(rs!=null) rs.close(); if(ps!=null) ps.close(); if(conn!=null) conn.close(); }
            }
        %>
    </table>
</div>
</div>

</body>
</html>
