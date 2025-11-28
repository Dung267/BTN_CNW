package controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import model.bean.Comment;
import model.bean.user;
import model.bo.CommentBO;
import model.bo.communicationbo;
import model.bean.baiviet;

@WebServlet("/CommentServlet")
public class CommentServlet extends HttpServlet {
    private CommentBO commentBO = new CommentBO();
    private communicationbo commBO = new communicationbo();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        user currentUser = (user) session.getAttribute("currentUser");
        if (currentUser == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        int baivietId = Integer.parseInt(request.getParameter("baivietId"));
        String content = request.getParameter("commentContent");

        Comment c = new Comment();
        c.setBaivietId(baivietId);
        c.setUserId(currentUser.getUserId());
        c.setContent(content);

        commentBO.addComment(c);

        // Lấy danh sách bài viết + comment map
        ArrayList<baiviet> publishedPosts = commBO.getBaiVietByStatus(1);
        Map<Integer, ArrayList<Comment>> commentsMap = new HashMap<>();
        for (baiviet bv : publishedPosts) {
            commentsMap.put(bv.getBaivietId(), commentBO.getCommentsByBaiviet(bv.getBaivietId()));
        }

        request.setAttribute("publishedPosts", publishedPosts);
        request.setAttribute("commentsMap", commentsMap);

        RequestDispatcher rd = request.getRequestDispatcher("/Communication.jsp");
        rd.forward(request, response);
    }
}
