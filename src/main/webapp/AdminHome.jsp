<%@ page import="com.pack1.AdminBean" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<!-- Bootstrap CDN -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f4f6f9;
}

.dashboard-card{
    border-radius:12px;
    transition:0.3s;
}

.dashboard-card:hover{
    transform:scale(1.05);
    box-shadow:0px 0px 20px rgba(0,0,0,0.15);
}
</style>

</head>

<body>

<%
   AdminBean ab = (AdminBean)session.getAttribute("abean");
%>

<!-- Navbar -->
<nav class="navbar navbar-dark bg-dark">
<div class="container-fluid">

<span class="navbar-brand">
Online Electronics Store - Admin Panel
</span>

<div class="text-white">
Welcome <b><%= ab.getA_fname() %></b>
&nbsp;&nbsp;
<a href="logout" class="btn btn-danger btn-sm">Logout</a>
</div>

</div>
</nav>


<!-- Dashboard -->
<div class="container mt-5">

<h3 class="text-center mb-4">Admin Dashboard</h3>

<div class="row">

<!-- Add Product -->
<div class="col-md-4">
<div class="card dashboard-card text-center p-4">
<h4>Add Product</h4>
<p>Add new electronics items to store</p>
<a href="addProduct.html" class="btn btn-primary">Add Product</a>
</div>
</div>

<!-- View Product -->
<div class="col-md-4">
<div class="card dashboard-card text-center p-4">
<h4>View Products</h4>
<p>Manage available products</p>
<a href="view" class="btn btn-success">View Products</a>
</div>
</div>

<!-- Logout -->
<div class="col-md-4">
<div class="card dashboard-card text-center p-4">
<h4>Logout</h4>
<p>Securely exit admin panel</p>
<a href="logout" class="btn btn-danger">Logout</a>
</div>
</div>

</div>

</div>

</body>
</html>