package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.bo.processinsertbo;

@WebServlet("/ProcessInsertServlet")
public class processinsertservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public processinsertservlet() {
        super();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/checkinsertservlet"); 
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
		String title = request.getParameter("title");
		String authorIdStr = request.getParameter("authorId"); 
		String danhmucIdStr = request.getParameter("danhmucid"); 
		String content = request.getParameter("content");
		String statusStr = request.getParameter("status"); 
		
		processinsertbo baiVietBo = new processinsertbo();
		
		boolean isSuccess = baiVietBo.insertNewPost(title, authorIdStr, danhmucIdStr, content, statusStr);
		
		if(isSuccess) {
            HttpSession session = request.getSession();
		    session.setAttribute("message", "✅ Bài viết **" + title + "** đã được thêm thành công!");
		    response.sendRedirect(request.getContextPath() + "/Baivietservlet");
            return;
		} else {
		    request.setAttribute("error", "❌ Lỗi: Không thể thêm bài viết. Vui lòng kiểm tra dữ liệu.");
            
            RequestDispatcher rd = request.getRequestDispatcher("/InsertServlet"); 
    		rd.forward(request,response);
		}
	}
}
