package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.RequestDispatcher;

import model.bean.user; 
import model.bo.checkloginbo;

@WebServlet("/checkloginservlet")
public class checkloginservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public checkloginservlet() {
        super();
    }
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost (request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String destination = null;
		//HttpSession session = request.getSession();
		
		String username = request.getParameter("username");
		String passwordStr = request.getParameter("password"); 
		
//		Boolean isLoggedIn = (Boolean) session.getAttribute("isLoggedIn");
//		user sessionUser = (user) session.getAttribute("currentUser"); 
		
		checkloginbo checkloginbo = new checkloginbo();
		
		boolean needsAuthentication = (username != null && passwordStr != null);
		
//        if (isLoggedIn != null && isLoggedIn && sessionUser != null) {
//            
//            destination = redirectToRolePage(sessionUser.getRole());
//            
//        } 
        if (needsAuthentication) {
            
            user authenticatedUser = checkloginbo.isValidUser(username, passwordStr);

            if(authenticatedUser != null) {
            	
            	int userRole = authenticatedUser.getUserId();
                System.out.println("DEBUG: User authenticated. Username: " + username);
                System.out.println("DEBUG: Role value read from User object is: " + userRole);
                
                HttpSession session = request.getSession(true);
                session.setAttribute("isLoggedIn", true);
                session.setAttribute("currentUser", authenticatedUser);
            	
//                session.setAttribute("isLoggedIn", true);
//                HttpSession session = request.getSession(true);
//                session.setAttribute("currentUser", authenticatedUser); 
//                => lưu session sau khi login
                
                destination = redirectToRolePage(authenticatedUser.getUserId());
                
            } 
            else {
//                session.setAttribute("isLoggedIn", false);
//                session.removeAttribute("currentUser");
                request.setAttribute("loginError", "Sai tên đăng nhập hoặc mật khẩu.");
                destination = "/Login.jsp";
            }
        }
        else {
            destination = "/Login.jsp";
        }
		RequestDispatcher rd = getServletContext().getRequestDispatcher(destination);
		rd.forward(request,response);
	}
	
	private String redirectToRolePage(int userId) {
	    if (userId == 1) {
	        return "/Admin.jsp";
	    } else if (userId != 1 ) {
	        return "/User.jsp";
	    } else {
	        return "/Index.jsp"; 
	    }
	}
}