package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.RequestDispatcher;
import java.util.ArrayList;

import model.bo.baivietbo;
import model.bean.baiviet; 
import model.bean.user;
import model.dao.favoritedao;


@WebServlet("/Baivietservlet")
public class Baivietservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Baivietservlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
        user currentUser = (user) session.getAttribute("currentUser");
        
        int currentUserId = -1;
        
        if (currentUser != null) {
            currentUserId = currentUser.getUserId();
        } else {
             response.sendRedirect(request.getContextPath() + "/Login.jsp");
             return; 
        }

		baivietbo baiVietBo = new baivietbo();
		
        ArrayList<baiviet> baiVietList = baiVietBo.getBaiVietByRole(currentUserId);
		
        
        request.setAttribute("baiVietList", baiVietList);
        System.out.println("SIZE = " + baiVietList.size());

        favoritedao fdao = new favoritedao();
        request.setAttribute("favoritedao", fdao);

        
        RequestDispatcher rd = request.getRequestDispatcher("/Baiviet.jsp");
        rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}
}