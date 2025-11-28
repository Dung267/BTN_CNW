<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="model.bean.baiviet" %>
<%@ page import="model.bean.user" %>
<%@ page import="java.util.Map" %>
<%@ page import="model.bean.Comment" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thông tin Bài viết đã xuất bản</title>
<link
      rel="stylesheet"
      href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css"
/>
<style>
    body { 
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; 
    background-color: #fff; 
    color: #333;
    margin: 0; 
    padding: 20px; 
    }
    .container { 
    max-width: 900px; 
    margin: 0 auto; 
    background: white; 
    padding: 30px; 
    border-radius: 12px; 
    box-shadow: 0 4px 12px rgba(0,0,0,0.1);
    }
    .container_search{
    background-color: #E7E7E7;
    width: 100%;
    border: 1px solid #ccc;
    border-radius: 12px;
    }
    .container_search-input{
    margin-right: 30px;
    }
    .container_search-btn{
    background:  #1CA8CB;
    margin-left: 30px;
    }
    .container_search-btn i{
    margin-right: 4px;
    }
    .container_search-btn:hover{
    background: #113D48;
    border: 1px solid #fff;
    }
    .sort-dropdown {
    width: 200px;
    position: relative;
    font-family: Segoe UI;
    margin-top: 12px;
    margin-bottom: 12px;
   }

   .sort-selected {
       padding: 8px 12px;
       background: #E7E7E7;
       border-radius: 12px;
       font-weight: 550;
       cursor: pointer;
       font-size: 16px;
       color: #6d6e77;
       display: flex;
       justify-content: space-between;
       align-items: center;
       border: 1px solid #ccc;
   }
   
   .sort-selected:hover {
       background: #dcdcdc;
   }

   .sort-options {
       list-style: none;
       margin: 0;
       padding: 10px 0;
       background: white;
       color: #113D48;
       border-radius: 12px;
       position: absolute;
       width: 100%;
       top: 50px;
       left: 0;
       box-shadow: 0 4px 15px rgba(0,0,0,0.15);
       border: 1px solid #ccc;
       display: none;
       z-index: 999;
       text-align: left;
   }
   
   .sort-options li {
       padding: 10px 15px;
       cursor: pointer;
       font-size: 16px;
       color: #113D48;
   }
   
   .sort-options li:hover {
       background: #f2f2f3;
   }

   .sort-options li.selected {
    background: #d0edf7;
    font-weight: bold;
   }
    
    h1 { 
    text-align: center; 
    color: #1CA8CB; 
    margin-bottom: 30px; 
    }
    .post-card { 
    border: 1px solid #dee2e6; 
    border-radius: 12px; 
    margin-bottom: 20px; 
    padding: 15px; 
    background-color: #ffffff; 
    transition: box-shadow 0.3s; 
    }
    .post-card:hover { 
    box-shadow: 0 4px 15px rgba(0,0,0,0.15); 
    }
    .post-title { 
    font-size: 1.2em; 
    font-weight: bold; 
    color: #6D6E77; 
    margin-bottom: 8px; 
    }
    .post-meta { 
    font-size: 0.9em; 
    color: #113D48; 
    margin-bottom: 10px; 
    }
    .post-time{
    font-size: 0.8em;
    color: #6D6E77;
    margin: 10px 0;
    }
    .post-content { 
    line-height: 1.6; 
    }
    .post-readmore { 
    color: #007bff; 
    text-decoration: none; 
    font-weight: bold; 
    display: block; 
    margin-top: 10px; 
    }
    .no-posts { 
    text-align: center; 
    color: #6c757d; 
    padding: 50px; 
    border: 1px dashed #ced4da; 
    border-radius: 12px; 
    }
    
    .comments {
    margin-top: 12px;
    border-top: 1px solid #ddd;
    padding-top: 8px;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; /* đảm bảo đồng bộ font */
    font-size: 14px;
    color: #333;
}

.comment {
    margin-bottom: 10px;
    padding: 8px 12px;
    background-color: #f5f5f5;
    border-radius: 8px;
    line-height: 1.4;
}

.comment b {
    font-weight: 600;
    color: #1CA8CB;
}

.comment-form textarea {
    width: 98%;
    min-height: 60px;
    padding: 8px 10px;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; /* giữ font đúng */
    font-size: 14px;
    border-radius: 8px;
    border: 1px solid #ccc;
    resize: vertical;
}

.comment-form button {
    margin-top: 8px;
    margin-left: 5px;
    padding: 6px 12px;
    border-radius: 12px;
    border: none;
    background-color: #1CA8CB;
    color: white;
    cursor: pointer;
}

.comment-form button:hover {
    background-color: #113D48;
}
    
</style>
</head>
<body>
    <div class="container">
        <h1>Bài viết đã Xuất bản</h1>
		<form action="SearchServlet" method="get" style="margin-bottom: 20px; text-align:center;">
		  <div class="container_search">
		  <input type="text" name="keyword" class="container_search-input"
           value="${param.keyword}"
           placeholder="Tìm kiếm bài viết..."
           style="padding:12px 0; width:77%; border:none; color: #82838B; background-color: #E7E7E7; font-size: 22px; outline: none; font-weight: 600;">
          <button type="submit" class="container_search-btn"
            style="padding:6px 15px; color:white; border:none; border-radius:12px; cursor:pointer; font-size: 16px;">
             <i class="bi bi-search"></i>Tìm kiếm
          </button>
		  </div>
		  <div class="sort-dropdown">
             <div class="sort-selected" id="sortSelected">
               <%= (request.getParameter("sortby") == null || request.getParameter("sortby").isEmpty())
                ? "Sắp xếp và hiển thị"
                : request.getParameter("sortby").equals("time") ? "Mới nhất" : "Theo tiêu đề" %>
              <i class="bi bi-chevron-down"></i>
           </div>

           <ul class="sort-options" id="sortOptions">
              <li data-value="time">Mới nhất</li>
              <li data-value="title">Theo tiêu đề</li>
          </ul>

          <!-- input ẩn gửi dữ liệu về servlet -->
         <input type="hidden" name="sortby" id="sortInput"
           value="<%= request.getParameter("sortby") == null ? "" : request.getParameter("sortby") %>">
         </div>  
         </form>
      <c:if test="${not empty param.keyword}">
         <p style="text-align:left; color:#6c757d; margin-bottom:25px; margin-left: 5px;">
             Kết quả tìm kiếm cho: <b>${param.keyword}</b>
         </p>
      </c:if>
		
        <% 
            // Lấy danh sách bài viết từ Request
            ArrayList<baiviet> publishedPosts = (ArrayList<baiviet>) request.getAttribute("publishedPosts");
           Map<Integer, ArrayList<Comment>> commentsMap = (Map<Integer, ArrayList<Comment>>) request.getAttribute("commentsMap");
           user currentUser = (user) session.getAttribute("currentUser");
        %>

        <% 
            if (publishedPosts != null && !publishedPosts.isEmpty()) { 
                for (baiviet bv : publishedPosts) { 
        %>
     <div class="post-card">

    <div style="text-align:right; margin-bottom:0px;">
    <% 
        user u = (user) session.getAttribute("currentUser");
        if (u != null && u.getRole() == 2) {  // chỉ user role 2 mới được like
    %>
        <button 
            id="fav-btn-<%= bv.getBaivietId() %>" 
            onclick="toggleFavorite(<%= bv.getBaivietId() %>)"
            style="background:#ccc; color:white; border:none; padding:6px 12px; border-radius:5px; cursor:pointer;">
            ...
        </button>
    <% } %>
    </div>
                        <div class="post-title"><%= bv.getTieude() %></div>
                        
                        <div class="post-meta">
                            Tác giả: <b><%= bv.getTacgiaName() %></b>
                        </div>
                        
                        <p class="post-content">
                            <%= bv.getNoidung() %>
                        </p>
                        
                        <div class="post-time">
                            Ngày đăng: <%= bv.getTime() %>
                        </div>
                        
                        <div class="comments">
                <h4><i class="bi bi-chat-square-dots" style="margin: 0 8px;"></i>Bình luận</h4>
                <%
                    ArrayList<Comment> comments = null;
                    if (commentsMap != null) comments = commentsMap.get(bv.getBaivietId());

                    if (comments != null && !comments.isEmpty()) {
                        for (Comment cm : comments) {
                %>
                    <div class="comment">
                        <b><%= cm.getUsername() %>:</b> <%= cm.getContent() %>
                        <span class="comment-time">(<%= cm.getTime() %>)</span>
                    </div>
                <%      }
                    } else { %>
                        <p style="color:#888;">Chưa có bình luận nào.</p>
                <% } %>

                <%-- Form bình luận nếu user đã đăng nhập --%>
                <% if (currentUser != null) { %>
                    <form class="comment-form" action="CommentServlet" method="post">
                        <input type="hidden" name="baivietId" value="<%= bv.getBaivietId() %>">
                        <textarea name="commentContent" rows="3" placeholder="Viết bình luận..." required></textarea>
                        <button type="submit"><i class="bi bi-send" style="margin-right: 8px;"></i>Gửi bình luận</button>
                    </form>
                <% } else { %>
                    <p style="color:#888;">Đăng nhập để bình luận.</p>
                <% } %>
            </div>
                                               
                    </div>
        <% 
                } 
            } else { 
        %>
                <div class="no-posts">
                    <p>Hiện chưa có bài viết nào được xuất bản.</p>
                </div>
        <% 
            }
        %>
        
        
    </div>
    <script>
    document.addEventListener("DOMContentLoaded", function() {

    <% if (publishedPosts != null) {
       for (baiviet bv : publishedPosts) { %>

        fetch("favorite?id=<%= bv.getBaivietId() %>&action=getStatus")
            .then(res => res.json())
            .then(data => {
                const btn = document.getElementById("fav-btn-<%= bv.getBaivietId() %>");
                if (!btn) return;

                if (data.favorite === true) {
                    btn.innerHTML = "💔 Bỏ yêu thích";
                    btn.style.background = "#555";
                } else {
                    btn.innerHTML = "❤️ Yêu thích";
                    btn.style.background = "#ff3366";
                }
            });

    <% } } %>

    });
    </script>
    
    <script>
    function toggleFavorite(id) {
    const btn = document.getElementById("fav-btn-" + id);

    fetch("favorite?id=" + id + "&action=toggle")
        .then(res => res.json())
        .then(data => {

            if (data.favorite === true) {
                btn.innerHTML = "💔 Bỏ yêu thích";
                btn.style.background = "#555";
            } else {
                btn.innerHTML = "❤️ Yêu thích";
                btn.style.background = "#ff3366";
            }

        })
        .catch(err => console.log(err));
     }
     </script>
    
<script>
const selected = document.getElementById("sortSelected");
const options = document.getElementById("sortOptions");
const input = document.getElementById("sortInput");

selected.onclick = () => {
    options.style.display = (options.style.display === "block") ? "none" : "block";
};

document.querySelectorAll("#sortOptions li").forEach(item => {
    item.onclick = () => {
        let value = item.getAttribute("data-value");

        // Update UI
        selected.innerHTML = item.innerHTML + ' <i class="bi bi-chevron-down"></i>';

        // Set value để submit form
        input.value = value;

        // Submit form tự động
        selected.closest("form").submit();
    };
});

// Đóng dropdown khi click ra ngoài
document.addEventListener("click", function(e) {
    if (!selected.contains(e.target) && !options.contains(e.target)) {
        options.style.display = "none";
    }
});
</script>
</body>
</html>