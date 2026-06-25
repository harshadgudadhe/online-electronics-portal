<%@page import="com.pack1.AdminBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Product Status</title>

<!-- Bootstrap CDN -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f4f6f9;
}

.status-card{
    background:white;
    padding:40px;
    border-radius:12px;
    box-shadow:0px 0px 20px rgba(0,0,0,0.15);
}
</style>

</head>

<body>

<%
AdminBean ab = (AdminBean)session.getAttribute("abean");
String name = ab.getA_fname();
String msg = (String)request.getAttribute("MSG");
%>

<!-- Navbar -->
<nav class="navbar navbar-dark bg-dark">
<div class="container-fluid">

<span class="navbar-brand">
Online Electronics Store - Admin Panel
</span>

<div>
<a href="view" class="btn btn-success btn-sm">View Products</a>
<a href="logout" class="btn btn-danger btn-sm">Logout</a>
</div>

</div>
</nav>


<!-- Status Section -->
<div class="container mt-5">

<div class="row justify-content-center">

<div class="col-md-6">

<div class="status-card text-center">

<h3 class="mb-3">Product Update Status</h3>

<hr>

<h4 class="text-primary">
Hello <%= name %>
</h4>

<p class="fs-5 mt-3">
<%= msg %>
</p>

<br>

<a href="addProduct.html" class="btn btn-primary me-2">
Add Product
</a>

<a href="view" class="btn btn-success me-2">
View Products
</a>

<a href="logout" class="btn btn-danger">
Logout
</a>

</div>

</div>

</div>

</div>

</body>
</html>