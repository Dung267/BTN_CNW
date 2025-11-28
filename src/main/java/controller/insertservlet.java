package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.bo.insertbo; 
import model.bean.danhmuc;
import model.bean.user;

@WebServlet("/InsertServlet")
public class insertservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public insertservlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
        user currentUser = (user) session.getAttribute("currentUser");
		
		if (currentUser != null) {
            int userId = currentUser.getUserId();
            request.setAttribute("authorId", userId);
            System.out.println("DEBUG (GET): Đã truyền authorId (userId) vào Request: " + userId);
        } else {
             response.sendRedirect(request.getContextPath() + "/Login.jsp");
             return; 
        }
		
		insertbo insertbo = new insertbo();
		
		ArrayList<danhmuc> categoryList = insertbo.getAllDanhMuc(); 
        
        request.setAttribute("categoryList", categoryList);
		RequestDispatcher rd = request.getRequestDispatcher("/Insert.jsp");
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
