<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Trang user</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">
<style>
    body {
        margin: 0;
        font-family: Arial, sans-serif;
        background-color: #f8f9fa;
    }

    /* Header cố định */
    .header {
        position: fixed;
        top: 0;
        left: 0;
        width: 100%;
        height: 60px;
        background-color: #fff;
        color: #1CA8CB;
        display: flex;
        justify-content: space-between;
        border: 1px solid #ccc;
        align-items: center;
        padding: 0 20px;
        z-index: 1000;
    }
    .header .user-info {
        font-weight: bold;
    }
    .header button {
        background-color: #ffffff;
        color: #1CA8CB;
        font-size: 16px;
        border: none;
        padding: 6px 12px;
        border-radius: 6px;
        font-weight: bold;
        cursor: pointer;
        transition: 0.3s;
        margin-right: 50px;
    }
    .header button i{
    margin-left: 12px;
    }
    .header button:hover {
        background-color: #f0f0f0;
    }

    /* Sidebar */
    .sidebar {
        position: fixed;
        top: 60px;
        left: 0;
        width: 300px;
        bottom: 0;
        background-color: #fff;
        border-right: 1px solid #ddd;
        padding: 12px 0;
        box-shadow: 2px 0 5px rgba(0,0,0,0.05);
    }
    .sidebar ul {
        list-style: none;
        padding: 0;
        margin: 0;
    }
    .sidebar ul li {
        padding: 12px 20px;
        cursor: pointer;
        font-weight: bold;
        color: #333;
        transition: 0.3s;
        margin-left: 12px;
    }
    .sidebar ul li i{
    margin-right: 12px;
    font-weight: 600;
    }
    .sidebar ul li:hover, .sidebar ul li.active {
        background-color: #E5EBEE;
        color: #113D48;
    }

    /* Main content */
    .main-content {
        margin-left: 200px;
        margin-top: 60px;
        padding: 20px;
        height: calc(100vh - 60px);
    }
    iframe {
        width: 100%;
        height: 100%;
        border: none;
    }
</style>
</head>
<body>

<!-- Header -->
<div class="header">
    <div class="user-info" style="display:flex; align-items:center;">
        <!-- Avatar cố định -->
        <img src="https://tse3.mm.bing.net/th/id/OIP.NRe7u-Bu5gtvxSl4Fd79WQHaHa?rs=1&pid=ImgDetMain&o=7&rm=3" 
             alt="Avatar" 
             style="width:40px; height:40px; border-radius:50%; margin-right:10px; object-fit:cover; border: 1px solid #ccc;">
        <!-- Tên user -->
        <span>Chào, ${sessionScope.currentUser.username}</span>
    </div>
    <form action="LogoutServlet" method="POST">
        <button type="submit">Đăng xuất <i class="bi bi-box-arrow-right"></i></button>
    </form>
</div>

<!-- Sidebar -->
<div class="sidebar">
    <ul>
        <li class="active" data-url="CommunicationServlet" onclick="loadContent(this)"><i class="bi bi-house"></i> Home</li>
        <li data-url="Baivietservlet" onclick="loadContent(this)"><i class="bi bi-journal"></i> My Post</li>
        <li data-url="InsertServlet" onclick="loadContent(this)"><i class="bi bi-patch-plus"></i> Insert</li>
        <li data-url="favorite-list" onclick="loadContent(this)"><i class="bi bi-bookmark-heart"></i> Favorites</li>
    </ul>
</div>

<!-- Main content -->
<div class="main-content">
    <iframe name="contentFrame" src="CommunicationServlet"></iframe>
</div>

<script>
function loadContent(el) {
    // Remove active class
    document.querySelectorAll('.sidebar ul li').forEach(li => li.classList.remove('active'));
    // Set active class
    el.classList.add('active');
    // Load servlet vào iframe
    document.querySelector('iframe[name="contentFrame"]').src = el.getAttribute('data-url');
}
</script>

</body>
</html>
