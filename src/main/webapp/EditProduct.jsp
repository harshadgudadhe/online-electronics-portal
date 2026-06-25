<%@ page import="com.pack1.AdminBean" %>
<%@ page import="com.pack1.ProductBean" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Product</title>

<!-- Bootstrap CDN -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f4f6f9;
}

.form-card{
    background:white;
    padding:35px;
    border-radius:12px;
    box-shadow:0px 0px 20px rgba(0,0,0,0.15);
}
</style>

</head>

<body>

<%
AdminBean ab = (AdminBean)session.getAttribute("abean");
ProductBean pb = (ProductBean)request.getAttribute("pbean");
%>

<!-- Navbar -->
<nav class="navbar navbar-dark bg-dark">
<div class="container-fluid">

<span class="navbar-brand">
Online Electronics Store - Admin Panel
</span>

<div>
<span class="text-white me-3">
Welcome <b><%= ab.getA_fname() %></b>
</span>

<a href="view" class="btn btn-success btn-sm">View Products</a>
<a href="logout" class="btn btn-danger btn-sm">Logout</a>
</div>

</div>
</nav>


<!-- Update Form -->
<div class="container mt-5">

<div class="row justify-content-center">

<div class="col-md-5">

<div class="form-card">

<h3 class="text-center mb-4">Update Product</h3>

<p class="text-center text-muted">
Edit product price and quantity
</p>

<hr>

<form action="update" method="post">

<!-- Price -->
<div class="mb-3">
<label class="form-label">Product Price</label>
<input type="number" 
name="pprice" 
value="<%= pb.getP_Price() %>" 
class="form-control"
required>
</div>

<!-- Quantity -->
<div class="mb-3">
<label class="form-label">Product Quantity</label>
<input type="number" 
name="pqty" 
value="<%= pb.getP_Qty() %>" 
class="form-control"
required>
</div>

<!-- Hidden Code -->
<input type="hidden" 
name="pcode" 
value="<%= pb.getP_Code() %>">

<!-- Buttons -->
<div class="d-grid mt-4">
<input type="submit" value="Update Product" class="btn btn-primary btn-lg">
</div>

</form>

</div>

</div>

</div>

</div>

</body>
</html>