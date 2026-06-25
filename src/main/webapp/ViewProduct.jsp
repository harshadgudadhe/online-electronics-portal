<%@page import="java.util.Iterator"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.pack1.ProductBean"%>
<%@page import="com.pack1.AdminBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Products</title>

<!-- Bootstrap CDN -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
    background-color:#f4f6f9;
}
</style>

</head>

<body>

<%
AdminBean ab  = (AdminBean)session.getAttribute("abean");
ArrayList<ProductBean> products = (ArrayList<ProductBean>)session.getAttribute("pList");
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

<a href="AdminHome.jsp" class="btn btn-light btn-sm">Dashboard</a>
<a href="logout" class="btn btn-danger btn-sm">Logout</a>
</div>

</div>
</nav>


<!-- Table Section -->
<div class="container mt-5">

<h3 class="text-center mb-4">Product Inventory</h3>

<%
if(products==null || products.size()==0)
{
%>

<div class="alert alert-warning text-center">
Products are not available in the inventory
</div>

<%
}
else
{
%>

<table class="table table-bordered table-striped table-hover text-center">

<thead class="table-dark">
<tr>
<th>Code</th>
<th>Name</th>
<th>Company</th>
<th>Price</th>
<th>Quantity</th>
<th>Edit</th>
<th>Delete</th>
</tr>
</thead>

<tbody>

<%
Iterator<ProductBean> itr = products.iterator();
while(itr.hasNext())
{
ProductBean pb = itr.next();
%>

<tr>
<td><%= pb.getP_Code() %></td>
<td><%= pb.getP_Name() %></td>
<td><%= pb.getP_Company() %></td>
<td><%= pb.getP_Price() %></td>
<td><%= pb.getP_Qty() %></td>

<td>
<a href="edit?pcode=<%= pb.getP_Code() %>" 
class="btn btn-primary btn-sm">
Edit
</a>
</td>

<td>
<a href="delete?pcode=<%= pb.getP_Code() %>" 
class="btn btn-danger btn-sm"
onclick="return confirm('Are you sure to delete this product?');">
Delete
</a>
</td>

</tr>

<%
}
%>

</tbody>
</table>

<%
}
%>

</div>

</body>
</html>