<%@page import="com.pack1.CustomerBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    CustomerBean cb = (CustomerBean)session.getAttribute("cbean");
    String cname = "";
    
    if(cb != null){
        cname = cb.getC_fname();
    } else {
        response.sendRedirect("login.jsp");   // Safety check
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Customer Home</title>

<style>
    body {
        margin: 0;
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #4e73df, #1cc88a);
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .container {
        background-color: white;
        padding: 40px;
        border-radius: 10px;
        box-shadow: 0px 8px 20px rgba(0,0,0,0.2);
        text-align: center;
        width: 400px;
    }

    h2 {
        color: #333;
        margin-bottom: 30px;
    }

    .btn {
        display: block;
        text-decoration: none;
        padding: 12px;
        margin: 10px 0;
        border-radius: 5px;
        font-weight: bold;
        transition: 0.3s;
    }

    .view-btn {
        background-color: #4e73df;
        color: white;
    }

    .view-btn:hover {
        background-color: #2e59d9;
    }

    .logout-btn {
        background-color: #e74a3b;
        color: white;
    }

    .logout-btn:hover {
        background-color: #c0392b;
    }
</style>

</head>
<body>

<div class="container">
    <h2>Welcome, <%= cname %> 👋</h2>
    
    <a href="ViewProduct" class="btn view-btn">View Products</a>
    <a href=customerLogout class="btn logout-btn">Logout</a>
</div>

</body>
</html>