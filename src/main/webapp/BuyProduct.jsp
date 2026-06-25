<%@page import="com.pack1.ProductBean"%>
<%@page import="com.pack1.CustomerBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    CustomerBean cb = (CustomerBean) session.getAttribute("cbean");
    ProductBean pb = (ProductBean) request.getAttribute("product");

    if(cb == null){
        response.sendRedirect("login.jsp");
        return;
    }

    if(pb == null){
        out.println("Product not found!");
        return;
    }

    String cname = cb.getC_fname();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Buy Product</title>

<style>
    body {
        margin: 0;
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #667eea, #764ba2);
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .container {
        background-color: #ffffff;
        padding: 40px;
        border-radius: 12px;
        width: 450px;
        box-shadow: 0px 10px 25px rgba(0,0,0,0.2);
    }

    h2 {
        text-align: center;
        margin-bottom: 25px;
        color: #333;
    }

    label {
        font-weight: bold;
        display: block;
        margin-top: 12px;
    }

    input {
        width: 100%;
        padding: 8px;
        margin-top: 5px;
        border-radius: 6px;
        border: 1px solid #ccc;
    }

    input[readonly] {
        background-color: #f2f2f2;
    }

    .btn {
        width: 100%;
        margin-top: 20px;
        padding: 12px;
        border: none;
        border-radius: 6px;
        background-color: #28a745;
        color: white;
        font-size: 16px;
        font-weight: bold;
        cursor: pointer;
        transition: 0.3s;
    }

    .btn:hover {
        background-color: #218838;
    }

    .back-link {
        text-align: center;
        margin-top: 15px;
    }

    .back-link a {
        text-decoration: none;
        color: #007bff;
        font-weight: bold;
    }

</style>

</head>
<body>

<div class="container">

    <h2>Welcome, <%= cname %> 👋</h2>

    <form action="updateProduct" method="post">

        <label>Product Code</label>
        <input type="text" name="pcode" 
               value="<%=pb.getP_Code()%>" readonly>

        <label>Product Name</label>
        <input type="text" name="pname" 
               value="<%=pb.getP_Name()%>" readonly>

        <label>Product Company</label>
        <input type="text" name="pcom" 
               value="<%=pb.getP_Company()%>" readonly>

        <label>Product Price</label>
        <input type="text" name="pprice" 
               value="<%=pb.getP_Price()%>" readonly>

        <label>Available Quantity</label>
        <input type="text" name="pqty" 
               value="<%=pb.getP_Qty()%>" readonly>

        <label>Required Quantity</label>
        <input type="number" name="rqty" 
               placeholder="Enter quantity to buy" required min="1">

        <input type="submit" value="Buy Product" class="btn">

    </form>

    <div class="back-link">
        <a href="ViewProduct">← Back to Products</a>
    </div>

</div>

</body>
</html>