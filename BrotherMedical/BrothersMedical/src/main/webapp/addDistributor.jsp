<%@ page session="true" %>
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
    <title>Add Distributor</title>
    <link rel="stylesheet" href="CSS/style.css">
    <!-- <style>
        .container {
            width: 50%;
            margin: auto;
            padding: 20px;
            border: 1px solid #ccc;
            border-radius: 8px;
            margin-top: 50px;
            box-shadow: 2px 2px 10px rgba(0,0,0,0.1);
        }
        input, select, button {
            width: 100%;
            padding: 10px;
            margin: 8px 0;
            border-radius: 4px;
            border: 1px solid #ccc;
        }
        button {
            background-color: #007BFF;
            color: white;
            border: none;
            cursor: pointer;
        }
        button:hover { background-color: #0056b3; }
        .message { color: green; margin-bottom: 10px; }
        .error { color: red; margin-bottom: 10px; }
    </style> -->
    <script src="js/main.js"></script>
    
</head>
<body>
<jsp:include page="navbar.jsp" />

<div class="container">
    <h2>Add Distributor</h2>

    <%-- Display messages --%>
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>
    <c:if test="${not empty success}">
        <div class="message">${success}</div>
    </c:if>

    <form method="post" action="addDistributor">
        <label for="name">Distributor Name:</label>
        <input type="text" id="name" name="name" placeholder="Enter distributor name" required>

        <label for="dist_type">Distributor Type:</label>
        <select id="dist_type" name="dist_type" required>
            <option value="">Select Type</option>
            <option value="human">Human</option>
            <option value="veterinary">Veterinary</option>
            <option value="confection">Confection</option>
            <option value="water">Water</option>
        </select>

        <label for="contact">Contact:</label>
        <input type="text" id="contact" name="contact" placeholder="Enter contact number">

        <label for="address">Address:</label>
        <input type="text" id="address" name="address" placeholder="Enter address">

        <button type="submit">Add Distributor</button>
    </form>
</div>

</body>
</html>
