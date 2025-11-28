package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.RequestDispatcher;

import model.bean.user;
import model.bo.checkregisterbo;

@WebServlet("/processregisterservlet")
public class processregisterservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public processregisterservlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.sendRedirect("Register.jsp");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
        request.setCharacterEncoding("UTF-8");

		String destination = null;
		
		String username = request.getParameter("username");
		String passwordStr = request.getParameter("password"); 
		String fullname = request.getParameter("fullname");
        int role = Integer.parseInt(request.getParameter("role")); 
        boolean isActive = Boolean.parseBoolean(request.getParameter("isActive"));

        user newUser = new user();
        newUser.setUsername(username);
        newUser.setPassword(passwordStr); 
        newUser.setFullname(fullname);
        newUser.setRole(role);
        newUser.setActive(isActive);
        
        checkregisterbo checkregisterbo = new checkregisterbo();
        
        if (checkregisterbo.isUsernameExists(username)) {
            request.setAttribute("registerError", "Tên đăng nhập đã được sử dụng. Vui lòng chọn tên khác.");
            destination = "/Register.jsp";
        } else {
            boolean success = checkregisterbo.registerNewUser(newUser);

            if (success) {
                request.setAttribute("login", "Đăng ký thành công! Vui lòng đăng nhập.");
                destination = "/Login.jsp";
            } else {
                request.setAttribute("registerError", "Đăng ký thất bại do lỗi hệ thống. Vui lòng thử lại.");
                destination = "/Register.jsp";
            }
        }
		
		RequestDispatcher rd = request.getRequestDispatcher(destination);
		rd.forward(request,response);
	}

}
