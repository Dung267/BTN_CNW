package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.bean.baiviet;
import model.bo.searchbo;
import model.dao.communicationdao;

@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");
        String sortby = request.getParameter("sortby");

        if (keyword == null) keyword = "";
        if (sortby == null) sortby = "";

        searchbo bo = new searchbo();
        ArrayList<baiviet> results = bo.search(keyword, sortby);

        request.setAttribute("publishedPosts", results);
        request.setAttribute("keyword", keyword);
        request.setAttribute("sortby", sortby);

        request.getRequestDispatcher("Communication.jsp").forward(request, response);
    }
}


