
<!DOCTYPE html>
<%@page import="java.util.Iterator"%>
<%@page import="com.pack1.ProductBean"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.pack1.CustomerBean"%>
<html>
<head>
<meta charset="UTF-8">
<title>View Products</title>

<!-- Bootstrap CDN -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background-color: #f4f6f9;
}
</style>

</head>

<body>

	<%
	CustomerBean cb = (CustomerBean) session.getAttribute("cbean");
	ArrayList<ProductBean> products = (ArrayList<ProductBean>) session.getAttribute("pList");
	%>

	<!-- Navbar -->
	<nav class="navbar navbar-dark bg-dark">
		<div class="container-fluid">

			<span class="navbar-brand"> Online Electronics Store -
				Customer Panel </span>

			<div>
				<span class="text-white me-3"> Welcome <b><%=cb.getC_fname()%></b>
				</span> <a href="CustomerHome.jsp" class="btn btn-light btn-sm">Dashboard</a>
				<a href="customerLogout" class="btn btn-danger btn-sm">Logout</a>
			</div>

		</div>
	</nav>


	<!-- Table Section -->
	<div class="container mt-5">

		<h3 class="text-center mb-4">Product Inventory</h3>

		<%
		if (products == null || products.size() == 0) {
		%>

		<div class="alert alert-warning text-center">Products are not
			available in the inventory</div>

		<%
		} else {
		%>

		<table
			class="table table-bordered table-striped table-hover text-center">

			<thead class="table-dark">
				<tr>
					<th>Code</th>
					<th>Name</th>
					<th>Company</th>
					<th>Price</th>
					<th>Quantity</th>
					<th></th>
				</tr>
			</thead>

			<tbody>

				<%
				Iterator<ProductBean> itr = products.iterator();
				while (itr.hasNext()) {
					ProductBean pb = itr.next();
				%>

				<tr>
					<td><%=pb.getP_Code()%></td>
					<td><%=pb.getP_Name()%></td>
					<td><%=pb.getP_Company()%></td>
					<td><%=pb.getP_Price()%></td>
					<td><%=pb.getP_Qty()%></td>
					<td><a href="buy?pcode=<%= pb.getP_Code() %>" class="btn btn-primary btn-sm">Buy</a></td>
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