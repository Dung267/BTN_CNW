package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.bo.checkpostbo; 

@WebServlet("/CheckPostServlet")
public class checkpostservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public checkpostservlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.sendRedirect(request.getContextPath() + "/Baivietservlet");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
        String baivietIdParam = request.getParameter("baivietId");
        String action = request.getParameter("action"); 
        
        if (action == null) {
             action = "check";
        }

        int baivietId = -1;
        int newStatus = -1;
        boolean success = false;
        
        try {
            baivietId = Integer.parseInt(baivietIdParam);
            
            if ("check".equalsIgnoreCase(action)) {
                newStatus = 1; 
            } else if ("uncheck".equalsIgnoreCase(action)) {
                newStatus = 2; 
            }
            
            if (newStatus != -1) {
                checkpostbo bo = new checkpostbo();
                success = bo.updateBaiVietStatus(baivietId, newStatus);
            }

        } catch (NumberFormatException e) {
            System.err.println("Lỗi NumberFormatException: baivietId không hợp lệ: " + baivietIdParam);
        } catch (Exception e) {
            e.printStackTrace();
        }

        HttpSession session = request.getSession();
        if (success) {
            session.setAttribute("message", "Cập nhật trạng thái bài viết thành công: ID " + baivietId);
        } else {
             session.setAttribute("message", "Lỗi: Không thể cập nhật trạng thái bài viết ID " + baivietId);
        }
        
        response.sendRedirect(request.getContextPath() + "/CommunicationServlet");
	}
}