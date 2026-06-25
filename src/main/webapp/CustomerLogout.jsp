<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    // Prevent back button access
    response.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
    response.setHeader("Pragma","no-cache");
    response.setDateHeader("Expires", 0);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Logout Successful</title>

<style>
    body {
        margin: 0;
        font-family: Arial, sans-serif;
        background: linear-gradient(to right, #11998e, #38ef7d); /* Same as previous pages */
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .card {
        background-color: #ffffff;
        padding: 40px;
        border-radius: 12px;
        width: 420px;
        text-align: center;
        box-shadow: 0px 8px 20px rgba(0,0,0,0.15);
    }

    h2 {
        color: #28a745;
        margin-bottom: 15px;
    }

    p {
        color: #444;
        font-size: 15px;
        margin-bottom: 25px;
        line-height: 1.6;
    }

    .btn {
        text-decoration: none;
        padding: 12px 22px;
        border-radius: 6px;
        font-weight: bold;
        background-color: #007bff;
        color: white;
        transition: 0.3s;
        display: inline-block;
    }

    .btn:hover {
        background-color: #0056b3;
    }
</style>

</head>
<body>

<div class="card">
    <h2>Logout Successful</h2>
    <p>
        Your session has been securely terminated.<br>
        Thank you for shopping with us.
    </p>

    <a href="index.html" class="btn">Go To Home</a>
</div>

</body>
</html>