<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Travel Register</title>

<!-- GOOGLE FONT -->
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600&display=swap" rel="stylesheet">

<style>
    body {
        margin: 0;
        padding: 0;
        font-family: 'Poppins', sans-serif;
        height: 100vh;
        background: url("https://images.unsplash.com/photo-1507525428034-b723cf961d3e")
                    no-repeat center center/cover;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .register-container {
        width: 380px;
        background: rgba(255, 255, 255, 0.92);
        padding: 30px;
        border-radius: 20px;
        box-shadow: 0 8px 25px rgba(0, 0, 0, 0.25);
        text-align: center;
        backdrop-filter: blur(5px);
    }

    h2 {
        color: #0E5F6F;
        margin-bottom: 20px;
        font-weight: 600;
    }

    .input-group {
        text-align: left;
        margin-bottom: 15px;
        margin-right: 26px;
    }

    .input-group label {
        color: #0E5F6F;
        font-weight: 500;
        font-size: 14px;
    }

    .input-group input {
        width: 100%;
        padding: 10px 12px;
        border-radius: 10px;
        border: 1px solid #ccc;
        margin-top: 5px;
        font-size: 15px;
        outline: none;
    }

    .btn {
        width: 100%;
        padding: 10px;
        background: #0E5F6F;
        color: white;
        font-size: 16px;
        border: none;
        border-radius: 10px;
        cursor: pointer;
        margin-top: 10px;
        transition: 0.3s;
    }

    .btn:hover {
        background: #093E48;
    }

    .success {
        color: green;
        font-weight: bold;
        margin-bottom: 10px;
        font-size: 14px;
    }

    .error {
        color: red;
        font-weight: bold;
        margin-bottom: 10px;
        font-size: 14px;
    }

    .login-link {
        margin-top: 15px;
        font-size: 14px;
        color: #0E5F6F;
    }

    .login-link a {
        text-decoration: underline;
        color: #0E5F6F;
        font-weight: 500;
    }
</style>

</head>
<body>

<div class="register-container">
    
    <% 
        String registerError = (String) request.getAttribute("registerError");
        if (registerError != null) {
    %>
        <p class="error"><%= registerError %></p>
    <% } %>

    <h2>Register</h2>

    <form action="processregisterservlet" method="POST">

        <div class="input-group">
            <label for="username">Username</label>
            <input type="text" id="username" name="username" placeholder="Enter your username" required>
        </div>

        <div class="input-group">
            <label for="password">Password</label>
            <input type="password" id="password" name="password" placeholder="At least 8 characters" required pattern=".{8,}" title="Password must be at least 8 characters">
        </div>

        <div class="input-group">
            <label for="fullname">Full Name</label>
            <input type="text" id="fullname" name="fullname" placeholder="Enter your full name" required>
        </div>

        <!-- Hidden fields -->
        <input type="hidden" name="role" value="2">
        <input type="hidden" name="isActive" value="true">

        <button type="submit" class="btn">Register</button>

    </form>

    <p class="login-link">
        Already have an account? <a href="Login.jsp">Login here</a>
    </p>

</div>

</body>
</html>
