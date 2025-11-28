package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.bo.processupdatebo; // Sử dụng lớp BO đã có
import model.bean.baiviet; // Cần thiết

@WebServlet("/processupdateservlet")
public class processupdateservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    public processupdateservlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        response.sendRedirect(request.getContextPath() + "/Baivietservlet");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");

        String baivietIdStr = request.getParameter("baivietId");
        String title = request.getParameter("title");
        String content = request.getParameter("content");
        
        int baivietId = -1;
        boolean success = false;
        
        
        
        try {
            baivietId = Integer.parseInt(baivietIdStr);
            
            if (baivietId != -1) {
                baiviet bvUpdate = new baiviet();
                bvUpdate.setBaivietId(baivietId);
                bvUpdate.setTieude(title);
                bvUpdate.setNoidung(content);
                processupdatebo bo = new processupdatebo();
                success = bo.updateBaiViet(bvUpdate);
            }

        } catch (NumberFormatException e) {
            System.err.println("Lỗi: ID bài viết không hợp lệ: " + baivietIdStr);
        } catch (Exception e) {
             e.printStackTrace();
        }

        HttpSession session = request.getSession();
        if (success) {
            session.setAttribute("message", "Cập nhật bài viết ID " + baivietId + " thành công!");
        } else {
             session.setAttribute("message", "LỖI: Cập nhật bài viết ID " + baivietId + " thất bại.");
        }
        
        response.sendRedirect(request.getContextPath() + "/Baivietservlet");
	}
}