<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, model.bean.baiviet" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Yêu thích</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">
<style>
    body {
        font-family: Arial, sans-serif;
        margin: 0;
        padding: 0;
        background: #fff;
    }

    .container {
        display: flex;
        height: 100vh;
        width: 90%;
        justify-content: center;
        margin-left: 100px;    
     }

    /* Sidebar */
    .sidebar {
        width: 32%;
        background: #ffffff;
        border-right: 1px solid #ddd;
        overflow-y: auto;
        padding: 15px;
    }

    .sidebar h2 {
        text-align: center;
        margin-bottom: 15px;
        color: #1CAFD6;
    }

    .item {
        padding: 12px;
        margin-bottom: 10px;
        background: #f1f1f1;
        color: #113D48;
        border-radius: 6px;
        cursor: pointer;
        transition: 0.2s;
        position: relative;
    }

    .item:hover {
        background: #e9e9e9;
    }

    /* Remove button */
    .remove-btn {
        position: absolute;
        right: 10px;
        top: 10px;
        color: red;
        font-weight: bold;
        text-decoration: none;
        font-size: 18px;
    }

    /* Content box */
    .content-box {
        width: 72%;
        padding: 20px;
        overflow-y: auto;
        background: #ffffff;
    }

    .content-box h2 {
        margin-top: 16px;
        color: #1CAFD6;
    }

</style>

<script>
function loadContent(id) {
    fetch("favorite-list?action=getContent&id=" + id)
        .then(res => res.text())
        .then(html => {
            document.getElementById("detailBox").innerHTML = html;
        })
        .catch(err => {
            document.getElementById("detailBox").innerHTML =
                "<p style='color:red;'>Lỗi tải nội dung!</p>";
        });
}
</script>

</head>
<body>

<div class="container">

    <!-- SIDEBAR LEFT -->
    <div class="sidebar">
        <h2><i class="bi bi-journal-bookmark"></i>  Danh sách yêu thích</h2>

        <%
            ArrayList<baiviet> list = (ArrayList<baiviet>) request.getAttribute("favorites");
            if (list == null || list.size() == 0) {
        %>
            <p>Không có bài viết yêu thích nào.</p>
        <%
            } else {
                for (baiviet b : list) {
        %>

        <div class="item" onclick="loadContent(<%= b.getBaivietId() %>)">
            <%= b.getTieude() %>

            <!-- remove favorite -->
            <a class="remove-btn"
               href="favorite-list?action=remove&id=<%= b.getBaivietId() %>"
               onclick="event.stopPropagation();">
                <i class="bi bi-bookmark-x"></i>
            </a>
        </div>

        <%  } } %>
    </div>

    <!-- CONTENT RIGHT -->
    <div class="content-box" id="detailBox">
        <h2>Chọn bài viết để xem nội dung</h2>
        <p>Click vào một bài viết trong danh sách bên trái.</p>
    </div>

</div>

</body>
</html>
