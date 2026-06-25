<%@page import="com.pack1.AdminBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Logout</title>

<!-- Bootstrap CDN -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background-color: #f4f6f9;
}

.logout-card {
	background: white;
	padding: 40px;
	border-radius: 12px;
	box-shadow: 0px 0px 20px rgba(0, 0, 0, 0.15);
}
</style>

</head>

<body>

	<%
	session.invalidate();
	%>

	<div class="container mt-5">

		<div class="row justify-content-center">

			<div class="col-md-6">

				<div class="logout-card text-center">

					<h2 class="text-success mb-3">Admin Logged Out Successfully</h2>

					<p class="text-muted">Thank you for using Online Electronics Store Admin Panel</p>

					<hr>

					<a href="index.html" class="btn btn-primary btn-lg"> Go to Home Page </a>

				</div>

			</div>

		</div>

	</div>
	<br>

</body>
</html>