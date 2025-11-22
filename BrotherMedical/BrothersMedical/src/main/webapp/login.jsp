<%@ page session="true" %>
<%
    String user = (String) session.getAttribute("user");
    if(user != null){
        response.sendRedirect("index.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - Medical Distributor</title>
    <link rel="stylesheet" href="CSS/style.css">
    <style>
    	/* Medical Distributor Management System - Simple but Unique CSS */

/* Reset and Base */
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: 'Segoe UI', system-ui, sans-serif;
    background: #f8fafc;
    color: #1e293b;
    line-height: 1.6;
}

/* Container */
.container {
    max-width: 1200px;
    margin: 20px auto;
    padding: 25px;
    background: white;
    border-radius: 12px;
    border-left: 4px solid #3b82f6;
    box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

/* Typography */
h1, h2, h3 {
    color: #1e293b;
    margin-bottom: 20px;
}

h2 {
    font-size: 1.8rem;
    font-weight: 600;
    position: relative;
    padding-bottom: 8px;
}

h2::after {
    content: '';
    position: absolute;
    bottom: 0;
    left: 0;
    width: 50px;
    height: 3px;
    background: #3b82f6;
    border-radius: 2px;
}

/* Navbar - Simple but Distinctive */
.navbar {
    background:linear-gradient(90deg, #000c24, #205aa5);
    padding: 0;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
    position: sticky;
    top: 0;
    z-index: 100;
}

.nav-left, .nav-right {
    display: inline-block;
}

.nav-left a, .nav-right a {
    color: #cbd5e1;
    text-decoration: none;
    padding: 18px 20px;
    display: inline-block;
    transition: all 0.2s ease;
    border-bottom: 3px solid transparent;
}

.nav-left a:hover, .nav-right a:hover {
    background: #334155;
    color: white;
    border-bottom-color: #3b82f6;
}

/* Dropdown */
.dropdown {
    position: relative;
    display: inline-block;
}

.dropdown-content {
    display: none;
    position: absolute;
    background: #1e293b;
    min-width: 160px;
    box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
    z-index: 101;
}

.dropdown-content a {
    display: block;
    padding: 14px 20px;
    border-bottom: 1px solid #334155;
}

.dropdown:hover .dropdown-content {
    display: block;
}

/* Forms - Clean and Focused */
form {
    background: #f8fafc;
    padding: 30px;
    border-radius: 8px;
    border: 1px solid #e2e8f0;
    margin: 20px 0;
}

label {
    display: block;
    margin-bottom: 6px;
    color: #374151;
    font-weight: 500;
}

input[type="text"],
input[type="password"],
input[type="number"],
input[type="date"],
select {
    width: 100%;
    padding: 12px 15px;
    margin-bottom: 18px;
    border: 2px solid #e2e8f0;
    border-radius: 6px;
    font-size: 14px;
    transition: border-color 0.2s ease;
    background: white;
}

input[type="text"]:focus,
input[type="password"]:focus,
input[type="number"]:focus,
input[type="date"]:focus,
select:focus {
    outline: none;
    border-color: #3b82f6;
}

/* Buttons - Minimal but Impactful */
button, .button {
    background: #3b82f6;
    color: white;
    padding: 12px 24px;
    border: none;
    border-radius: 6px;
    font-size: 14px;
    font-weight: 500;
    cursor: pointer;
    text-decoration: none;
    display: inline-block;
    transition: all 0.2s ease;
    margin: 4px;
}

button:hover, .button:hover {
    background: #2563eb;
    transform: translateY(-1px);
}

.delete {
    background: #ef4444;
}

.delete:hover {
    background: #dc2626;
}

.addTxn {
    background: #10b981;
    color: white;
}

.addTxn:hover {
    background: #059669;
}

/* Tables - Clean Grid Design */
table {
    width: 100%;
    border-collapse: collapse;
    background: white;
    border-radius: 8px;
    overflow: hidden;
    border: 1px solid #e2e8f0;
    margin: 20px 0;
}

th {
    background: #f1f5f9;
    color: #1e293b;
    padding: 16px;
    text-align: left;
    font-weight: 600;
    font-size: 14px;
    border-bottom: 1px solid #e2e8f0;
}

td {
    padding: 14px 16px;
    border-bottom: 1px solid #f1f5f9;
}

tr:hover td {
    background: #f8fafc;
}

/* Messages */
.error {
    background: #fef2f2;
    color: #991b1b;
    padding: 14px 18px;
    border-radius: 6px;
    border-left: 4px solid #ef4444;
    margin: 15px 0;
}

.message, .success {
    background: #f0fdf4;
    color: #166534;
    padding: 14px 18px;
    border-radius: 6px;
    border-left: 4px solid #10b981;
    margin: 15px 0;
}

/* Login Page */
body:has(.login-container) {
    display: flex;
    align-items: center;
    justify-content: center;
    min-height: 100vh;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
   
}

.login-container {
    background: white;
    padding: 40px;
    border-radius: 12px;
    width: 380px;
    box-shadow: 0 10px 25px rgba(0, 0, 0, 0.15);
    border-top: 4px solid #3b82f6;
}

.login-container h2 {
    text-align: center;
    margin-bottom: 30px;
    color: #1e293b;
}

.login-container input {
    margin-bottom: 16px;
}

.login-container button {
    width: 100%;
    padding: 14px;
    margin-top: 10px;
}

/* Unique Touch - Floating Action Elements */
.navbar {
    position: relative;
}

.navbar::after {
    content: '';
    position: absolute;
    bottom: -2px;
    left: 0;
    right: 0;
    height: 2px;
    background: linear-gradient(90deg, #3b82f6, #10b981, #f59e0b, #ef4444);
    animation: shimmer 3s ease-in-out infinite;
}

footer {
    background: #085aa1;
    color: white;
    padding: 30px 20px;
    text-align: center;
    font-family: Arial, sans-serif;
    margin-top: 50px;
    border-radius: 10px 10px 0 0;
}

footer p {
    margin: 5px 0;
}

footer a {
    color: white;
    margin: 0 10px;
    text-decoration: none;
}

footer a:hover {
    text-decoration: underline;
}


@keyframes shimmer {
    0%, 100% { opacity: 0.3; }
    50% { opacity: 1; }
}

/* Card-like sections */
.card {
    background: white;
    border-radius: 8px;
    padding: 25px;
    border: 1px solid #e2e8f0;
    border-left: 4px solid #3b82f6;
    margin: 15px 0;
}

/* Simple stats display */
h3[style*="color:red"] {
    background: #fef2f2;
    color: #991b1b !important;
    padding: 12px 16px;
    border-radius: 6px;
    border-left: 4px solid #ef4444;
    display: inline-block;
    margin-top: 15px;
}

/* Responsive */
@media (max-width: 768px) {
    .container {
        margin: 10px;
        padding: 20px;
    }
    
    .navbar {
        text-align: center;
    }
    
    .nav-left a, .nav-right a {
        padding: 12px 16px;
        font-size: 14px;
    }
    
    .dropdown-content {
        position: relative;
        display: block;
        background: #334155;
        margin-top: 5px;
        border-radius: 4px;
    }
    
    table {
        font-size: 13px;
    }
    
    th, td {
        padding: 10px 8px;
    }
    
    .login-container {
        width: 90%;
        margin: 20px;
        padding: 30px;
    }
}

/* Subtle animations */
.container, form, table, .card {
    animation: fadeInUp 0.3s ease-out;
}

@keyframes fadeInUp {
    from {
        opacity: 0;
        transform: translateY(10px);
    }
    to {
        opacity: 1;
        transform: translateY(0);
    }
}

/* Clean scrollbar */
::-webkit-scrollbar {
    width: 6px;
}

::-webkit-scrollbar-track {
    background: #f1f5f9;
}

::-webkit-scrollbar-thumb {
    background: #cbd5e1;
    border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
    background: #94a3b8;
}
    </style>
</head>
<body >

<div class="login-container" >
    <h2>Login</h2>

    <%-- Display error message from servlet --%>
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form method="post" action="login">
        <input type="text" name="username" placeholder="Username" required autofocus>
        <input type="password" name="password" placeholder="Password" required>
        <button type="submit">Login</button>
    </form>
</div>

</body>
</html>
