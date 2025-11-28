<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="model.bean.baiviet" %>
<%@ page import="model.bean.user" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Danh Sách Bài Viết</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">

<style>
    body {
        font-family: Arial, sans-serif;
        margin: 0;
        padding: 20px;
        background: #fff;
    }

    h1 {
        text-align: center;
        color: #1CA8CB;
        margin-bottom: 20px;
    }
    h1 i{
    margin-right: 20px;
    }

    .container {
        width: 90%;
        margin: auto;
        margin-right: -12px;
        background: #fff;
        padding: 20px;
        padding-bottom: 100px;
        border-radius: 12px;
        box-shadow: 0 2px 8px rgba(0,0,0,0.1);
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 15px;
        border-radius: 10px;
        overflow: hidden;
    }

    th {
        background: #1CA8CB;
        color: white;
        padding: 12px;
        text-align: left;
        font-size: 14px;
    }

    td {
    padding: 10px;
    border-bottom: 1px solid #eee;
    font-size: 14px;
    vertical-align: top;
    word-wrap: break-word;
    white-space: normal;
    }

    td.content-col {
    max-width: 300px;   /* bạn có thể chỉnh */
    white-space: pre-wrap;  /* giữ nguyên xuống dòng như trong DB */
    }
    

    tr:hover {
        background: #f1f9ff;
    }

    .action-btn {
        padding: 6px 12px;
        border-radius: 6px;
        border: none;
        cursor: pointer;
        font-weight: bold;
        transition: 0.2s;
    }

    .check { background: #4CAF50; color: white; }
    .check:hover { background: #3e8e41; }

    .uncheck-btn { background: #ff9800; color: white; }
    .uncheck-btn:hover { background: #e68900; }

    .update-btn {
        background: #2196F3;
        color: white;
        text-decoration: none;
        padding: 6px 12px;
        border-radius: 6px;
        margin-right: 5px;
    }
    .update-btn:hover { background: #0b7dda; }

    .delete-btn {
        background: #e53935;
        color: white;
        text-decoration: none;
        padding: 6px 12px;
        border-radius: 6px;
    }
    .delete-btn:hover { background: #c62828; }

    .message {
        text-align: center;
        color: green;
        font-weight: bold;
    }

    .top-btn {
        display: inline-block;
        margin-top: 15px;
        padding: 10px 16px;
        background: #1CA8CB;
        color: white;
        border-radius: 8px;
        text-decoration: none;
        font-weight: bold;
        outline: none;
        border: 1px solid #ccc;
    }
    .btn_add{
       float:right;
    }

    .top-btn:hover { background: #1585a2; }
</style>

</head>
<body>

<h1><i class="bi bi-journal-text"></i> Danh Sách Bài Viết</h1>

<div class="container">

    <%  
        Integer currentUserIdObj = (Integer) request.getAttribute("currentUserId");
        int currentUserId = (currentUserIdObj != null) ? currentUserIdObj : -1;

        if (currentUserId == -1) {
            user currentUser = (user) session.getAttribute("currentUser");
            if (currentUser != null) currentUserId = currentUser.getUserId();
        }

        String successMessage = (String) session.getAttribute("message");
        if (successMessage != null) {
    %>
        <p class="message"><%= successMessage %></p>
    <% session.removeAttribute("message"); } %>

    <%
        ArrayList<baiviet> baiVietList = (ArrayList<baiviet>) request.getAttribute("baiVietList");
    %>

    <% if (baiVietList != null && !baiVietList.isEmpty()) { %>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Tiêu đề</th>
                <th>Tác giả</th>
                <th>Nội dung</th>
                <th>Danh mục</th>
                <th>Trạng thái</th>
                <th>Hành động</th>
            </tr>
        </thead>

        <tbody>
        <% for (baiviet bv : baiVietList) { %>
            <tr>
                <td style="text-align: center;"><%= bv.getBaivietId() %></td>
                <td><%= bv.getTieude() %></td>
                <td style="text-align: center;"><%= bv.getTacgiaId() %></td>
                <td class="content-col"><%= bv.getNoidung() %></td>
                <td style="text-align: center;"><%= bv.getDanhmucid() %></td>
                <td style="text-align: center;"><%= bv.getStatus() %></td>

                <td>
                    <% if (currentUserId == 1 && bv.getStatus() == 0) { %>
                        <form action="CheckPostServlet" method="POST" style="display:inline;">
                            <input type="hidden" name="baivietId" value="<%= bv.getBaivietId() %>">
                            <button type="submit" class="action-btn check"><i class="bi bi-check-circle"></i></button>
                        </form>

                        <form action="CheckPostServlet" method="POST" style="display:inline;">
                            <input type="hidden" name="baivietId" value="<%= bv.getBaivietId() %>">
                            <input type="hidden" name="action" value="uncheck">
                            <button type="submit" class="action-btn uncheck-btn"><i class="bi bi-x-circle"></i></button>
                        </form>
                    <% } %>

                    <a class="update-btn" href="UpdateServlet?id=<%= bv.getBaivietId() %>"><i class="bi bi-box-arrow-up"></i></a>
                    <a class="delete-btn" href="DeleteServlet?id=<%= bv.getBaivietId() %>"><i class="bi bi-trash"></i></a>
                </td>
            </tr>
        <% } %>
        </tbody>
    </table>

    <% } else { %>
        <p style="text-align: center; color: gray;">Không tìm thấy bài viết nào.</p>
    <% } %>

    <br>
    <a href="InsertServlet" class="top-btn btn_add"><i class="bi bi-patch-plus" style="margin-right: 8px;"></i> Bài Viết Mới</a>
</div>

</body>
</html>
