package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.bo.deletebo; 

@WebServlet("/DeleteServlet")
public class deleteservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public deleteservlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        int id = -1;
        
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            System.err.println("Lỗi: ID bài viết không hợp lệ: " + idStr);
        } 

        
        deletebo deleteBo = new deletebo();
        boolean isSuccess = false;
        
        
        if (id > 0) {
            isSuccess = deleteBo.deleteBaiViet(id);
        }
        
        HttpSession session = request.getSession();
        
        if (isSuccess) {
            session.setAttribute("message", "✅ Xóa bài viết có ID: **" + id + "** thành công!");
        } else {
            session.setAttribute("message", "❌ Lỗi: Không thể xóa bài viết có ID: **" + id + "**. (Có thể ID không tồn tại).");
        }
        
        response.sendRedirect(request.getContextPath() + "/Baivietservlet");
	} 

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}