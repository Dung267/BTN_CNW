<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">
<title>Cập Nhật Bài Viết - ${requestScope.baiviet.tieude}</title>
<style>
    body { 
    font-family: Arial, sans-serif; 
    background-color: #f4f4f4; 
    padding: 20px; 
    }
    .container { 
    max-width: 600px; 
    margin: auto; 
    background: white; 
    padding: 30px; 
    padding-bottom: 12px;
    border-radius: 8px; 
    box-shadow: 0 4px 8px rgba(0,0,0,0.1); 
    }
    h2 { 
    color: #1CA8CB; 
    text-align: center; 
    margin-bottom: 20px; 
    }
    label { 
    display: block; 
    margin-top: 15px; 
    font-weight: bold; 
    color: #113D48;
    }
    input[type="text"], textarea { 
        width: 100%; 
        padding: 10px; 
        margin-top: 5px; 
        border: 1px solid #ccc; 
        border-radius: 4px; 
        box-sizing: border-box; 
        outline: none;
    }
    textarea { resize: vertical; height: 150px; }
    btn{
    display: inline-flex;
    flex-direction: row;
    justify-content: center;
    padding: 12px;
    }
    button { 
        background-color: #1CA8CB; 
        color: #fff; 
        padding: 12px 20px; 
        border: 1px solid #fff; 
        border-radius: 12px; 
        cursor: pointer; 
        width: 30%; 
        margin-top: 20px;
        font-size: 16px; 
        transition: background-color 0.3s;
        margin-left: 70%;
    }
    button:hover { 
    background-color: #113D48; 
    }
</style>
</head>
<body>
    <div class="container">
        <h2>Cập Nhật Bài Viết</h2>
        
        <form action="processupdateservlet" method="post">
            <input type="hidden" name="baivietId" value="${requestScope.baiviet.baivietId}">
            <label for="title">Tiêu đề:</label>
            <input type="text" id="title" name="title" value="${requestScope.baiviet.tieude}" required>

            <label for="content">Nội dung:</label>
            <textarea id="content" name="content" required>${requestScope.baiviet.noidung}</textarea>
            <div class="btn">
            <button type="submit"><i class="bi bi-floppy2" style="margin-right: 12px;"></i>Lưu Cập Nhật</button>
            <p style="text-align: center; width:10%; color: #1CA8CB; border-radius: 12px; margin-top: 0px;"><a href="Baivietservlet" style="color: #1CA8CB; text-decoration: none;"><i class="bi bi-box-arrow-in-left" style="margin-right: 8px;font-size: 20px;"></i></a></p>
            </div>   
        </form>
    </div>
</body>
</html>