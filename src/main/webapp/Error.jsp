<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <h1>
       <%
          String errorMsg = (String)request.getAttribute("msg");
          response.sendError(HttpServletResponse.SC_NOT_FOUND, errorMsg);
       %>
       <%=errorMsg%>
       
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
    </h1>
</body>
</html>