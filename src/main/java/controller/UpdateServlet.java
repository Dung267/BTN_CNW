package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.RequestDispatcher; 
import model.bo.Updatebo;
import model.bean.baiviet;

@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    public UpdateServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String idStr = request.getParameter("id");
	 	int id = -1;
	 	
	 	try {
	 	    id = Integer.parseInt(idStr);
	 	} catch (NumberFormatException e) {
	 	    System.err.println("Lỗi: ID bài viết không hợp lệ: " + idStr);
	 	    response.sendRedirect(request.getContextPath() + "/Baivietservlet");
	 	    return;
	 	} 

        if (id != -1) {
        	Updatebo bo = new Updatebo();
            baiviet currentBaiViet = bo.getBaiVietById(id);
            
            if (currentBaiViet != null) {
                request.setAttribute("baiviet", currentBaiViet);
                System.out.println("DEBUG: Đã tải bài viết ID " + id + " với tiêu đề: " + currentBaiViet.getTieude());
                
                RequestDispatcher rd = request.getRequestDispatcher("/Update.jsp");
                rd.forward(request, response);
                return;
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/Baivietservlet");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}