<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thêm Bài Viết Mới</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #fff;
        padding: 40px 0;
        margin: 0;
    }

    .container {
        width: 650px;
        margin: auto;
        background: #ffffff;
        padding: 30px 35px;
        border-radius: 14px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.12);
    }

    h2 {
        text-align: center;
        color: #1CA8CB;
        margin-bottom: 25px;
        font-size: 26px;
    }

    label {
        display: block;
        font-weight: bold;
        margin-top: 18px;
        color: #113D48;
    }

    input[type="text"], textarea, select {
        width: 100%;
        padding: 12px;
        margin-top: 6px;
        border: 1px solid #d5d5d5;
        border-radius: 8px;
        box-sizing: border-box;
        font-size: 15px;
        background: #fafafa;
        transition: 0.2s;
    }

    input:focus, textarea:focus, select:focus {
        border-color: #1CA8CB;
        background: #fff;
        outline: none;
        box-shadow: 0 0 4px rgba(28,168,203,0.3);
    }

    textarea {
        resize: vertical;
        min-height: 160px;
    }

    button {
        width: 30%;
        margin-top: 25px;
        padding: 14px;
        border: none;
        border-radius: 12px;
        font-size: 17px;
        font-weight: bold;
        background-color: #1CA8CB;
        color: white;
        cursor: pointer;
        transition: 0.25s;
    }
    button i{
    margin-right: 12px;
    }
    button:hover {
        background-color: #113D48;
    }
</style>

</head>
<body>

<div class="container">
    <h2>Thêm Bài Viết Mới</h2>

    <form action="<%= request.getContextPath() %>/ProcessInsertServlet" method="post">

        <label for="title">Tiêu đề:</label>
        <input type="text" id="title" name="title" required>

        <label for="author">ID Tác giả:</label>
        <input 
            type="text"
            id="author"
            name="authorId"
            value="${requestScope.authorId}"
            readonly
            required>

        <label for="category">Danh mục:</label>
        <select id="category" name="danhmucid" required>
            <option value="">-- Chọn danh mục --</option>

            <%
                for (model.bean.danhmuc dm : (java.util.List<model.bean.danhmuc>) request.getAttribute("categoryList")) {
            %>
                <option value="<%= dm.getDanhmucId() %>">
                    <%= dm.getTitle() %>
                </option>
            <%
                }
            %>
        </select>

        <label for="content">Nội dung:</label>
        <textarea id="content" name="content" required></textarea>

        <input type="hidden" name="status" value="0">

        <button type="submit"><i class="bi bi-floppy"></i>Lưu Bài Viết</button>
    </form>
</div>

</body>
</html>
