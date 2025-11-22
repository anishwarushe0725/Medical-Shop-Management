<%@ page session="true" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medical.model.Distributor" %>
<%@ page import="com.medical.dao.DistributorDAO" %>
<%
    String user = (String) session.getAttribute("user");
    if(user == null){
        response.sendRedirect("login.jsp");
        return;
    }

    String typeParam = request.getParameter("type");
    DistributorDAO distributorDAO = new DistributorDAO();
    List<Distributor> distributors = null;
    if(typeParam != null && !typeParam.isEmpty()){
        distributors = distributorDAO.getByType(typeParam);
    } else {
        distributors = distributorDAO.getAllDistributors();
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Show Distributor</title>
    <link rel="stylesheet" href="CSS/style.css">
    
    <script src="js/main.js"></script>
    
</head>
<body>

<jsp:include page="navbar.jsp" />

<div class="container">
    <h2>Distributor List <% if(typeParam != null) out.print(" - " + typeParam); %></h2>

    <% if(distributors != null && !distributors.isEmpty()) { %>
        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Type</th>
                <th>Contact</th>
                <th>Address</th>
                <th>Actions</th>
            </tr>
            <% for(Distributor d : distributors) { %>
                <tr>
                    <td><%= d.getId() %></td>
                    <td><%= d.getName() %></td>
                    <td><%= d.getDistType() %></td>
                    <td><%= d.getContact() %></td>
                    <td><%= d.getAddress() %></td>
                    <td>
                        <!-- Delete distributor -->
                        <form method="post" action="deleteDistributor" style="display:inline;border:none;background-color:white">
                            <input type="hidden" name="id" value="<%= d.getId() %>" />
                            <button type="submit" class="delete" onclick="return confirm('Are you sure you want to delete this distributor?');">Delete</button>
                        </form>
                        <!-- Add transaction -->
                        <a href="addTransaction?distributorId=<%= d.getId() %>" class="button addTxn">Add Transaction</a>
                    </td>
                </tr>
            <% } %>
        </table>
    <% } else { %>
        <p>No distributors found.</p>
    <% } %>
</div>

</body>
</html>
