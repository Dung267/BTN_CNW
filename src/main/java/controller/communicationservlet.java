package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.bo.CommentBO;
import model.bo.communicationbo;
import model.bean.Comment;
import model.bean.baiviet; 

@WebServlet("/CommunicationServlet")
public class communicationservlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        communicationbo communicationbo = new communicationbo();

        ArrayList<baiviet> publishedPosts = communicationbo.getBaiVietByStatus(1); 
        request.setAttribute("publishedPosts", publishedPosts);

        // Tạo map bài viết -> danh sách comment
        CommentBO commentBO = new CommentBO();
        Map<Integer, ArrayList<Comment>> commentsMap = new HashMap<>();
        for (baiviet bv : publishedPosts) {
            ArrayList<Comment> list = commentBO.getCommentsByBaiviet(bv.getBaivietId());
            commentsMap.put(bv.getBaivietId(), list);
        }
        request.setAttribute("commentsMap", commentsMap);

        RequestDispatcher rd = request.getRequestDispatcher("/Communication.jsp"); 
        rd.forward(request, response);
    }
}
