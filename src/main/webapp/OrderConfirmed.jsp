<%@page import="com.pack1.CustomerBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    CustomerBean cb = (CustomerBean)session.getAttribute("cbean");
    String data = (String)session.getAttribute("msg");
    Integer total = (Integer)session.getAttribute("total");

    if(cb == null){
        response.sendRedirect("login.jsp");
        return;
    }

    String cname = cb.getC_fname();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmed</title>

<style>
    body {
        margin: 0;
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #11998e, #38ef7d);
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .card {
        background-color: white;
        padding: 40px;
        border-radius: 12px;
        width: 450px;
        text-align: center;
        box-shadow: 0px 10px 25px rgba(0,0,0,0.2);
    }

    h2 {
        color: #28a745;
        margin-bottom: 20px;
    }

    .amount {
        font-size: 22px;
        font-weight: bold;
        color: #e74a3b;
        margin: 15px 0;
    }

    .message {
        margin: 15px 0;
        color: #333;
        font-size: 16px;
    }

    .btn {
        display: block;
        text-decoration: none;
        padding: 12px;
        margin: 10px 0;
        border-radius: 6px;
        font-weight: bold;
        transition: 0.3s;
    }

    .view-btn {
        background-color: #007bff;
        color: white;
    }

    .view-btn:hover {
        background-color: #0056b3;
    }

    .logout-btn {
        background-color: #dc3545;
        color: white;
    }

    .logout-btn:hover {
        background-color: #a71d2a;
    }
</style>

</head>
<body>

<div class="card">

    <h2>✅ Order Confirmed!</h2>

    <p>Hello, <strong><%= cname %></strong></p>

    <div class="amount">
        Total Charged: ₹ <%= total != null ? total : 0 %>
    </div>

    <div class="message">
        <%= data != null ? data : "Thank you for your purchase!" %>
    </div>

    <a href="ViewProduct" class="btn view-btn">View More Products</a>
    <a href="customerLogout" class="btn logout-btn">Logout</a>

</div>

</body>
</html>