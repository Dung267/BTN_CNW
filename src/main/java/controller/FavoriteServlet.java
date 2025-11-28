package controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;
import model.bo.favoritebo;
import model.bean.user;

@WebServlet("/favorite")
public class FavoriteServlet extends HttpServlet {

    private favoritebo bo = new favoritebo();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            out.write("{\"error\": \"Chưa đăng nhập\"}");
            return;
        }

        user currentUser = (user) session.getAttribute("currentUser");
        if (currentUser == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            out.write("{\"error\": \"Chưa đăng nhập\"}");
            return;
        }

        String idParam = request.getParameter("id");
        String action = request.getParameter("action");

        if (idParam == null || action == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.write("{\"error\": \"Thiếu tham số\"}");
            return;
        }

        int baivietId;
        try {
            baivietId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.write("{\"error\": \"id không hợp lệ\"}");
            return;
        }

        try {

            // ⭐ 1. LẤY TRẠNG THÁI HIỆN TẠI
            if ("getStatus".equals(action)) {
                boolean isFav = bo.isFavorite(currentUser.getUserId(), baivietId);
                out.write("{\"favorite\": " + isFav + "}");
                return;
            }

            // ⭐ 2. TOGGLE
            if ("toggle".equals(action)) {
                boolean isFav = bo.isFavorite(currentUser.getUserId(), baivietId);

                if (isFav) {
                    bo.removeFavorite(currentUser.getUserId(), baivietId);
                    out.write("{\"favorite\": false}");
                } else {
                    bo.addFavorite(currentUser.getUserId(), baivietId);
                    out.write("{\"favorite\": true}");
                }
                return;
            }

            // Sai action
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.write("{\"error\": \"Action không hợp lệ\"}");

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.write("{\"error\": \"Lỗi server\"}");
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
