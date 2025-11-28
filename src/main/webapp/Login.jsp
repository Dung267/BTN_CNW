<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Travel Login</title>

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

    .login-container {
        width: 350px;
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

    .reset-btn {
        margin-top: 10px;
        color: #0E5F6F;
        cursor: pointer;
        text-decoration: underline;
        font-size: 14px;
    }

    .success {
        color: green;
        font-weight: bold;
        margin-bottom: 10px;
        font-size: 14px;
    }
</style>

</head>
<body>

    <div class="login-container">
        <% 
            String loginSuccess = (String) request.getAttribute("login");
            if (loginSuccess != null) {
        %>
            <p class="success"><%= loginSuccess %></p>
        <% } %>

        <h2>Welcome Back</h2>

        <form action="checkloginservlet" method="post">
            <div class="input-group">
                <label>Username</label>
                <input type="text" name="username" placeholder="Enter your username" required>
            </div>

            <div class="input-group">
                <label>Password</label>
                <input type="password" name="password" placeholder="Enter your password" required>
            </div>

            <button type="submit" class="btn">Login</button>
            <div class="reset-btn" onclick="document.forms[0].reset()">Reset</div>
        </form>
    </div>

</body>
</html>
