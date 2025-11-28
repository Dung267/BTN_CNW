package controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.ArrayList;
import model.bean.user;
import model.bean.baiviet;
import model.bo.favoritebo;

@WebServlet("/favorite-list")
public class FavoriteListServlet extends HttpServlet {

    private favoritebo bo = new favoritebo();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy action (nếu có)
        String action = request.getParameter("action");

        HttpSession session = request.getSession();
        user currentUser = (user) session.getAttribute("currentUser");

        if (currentUser == null) {
            // Nếu request AJAX, trả 401; nếu request thường, redirect login
            if ("getContent".equals(action) || "remove".equals(action)) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("{\"error\":\"Chưa đăng nhập\"}");
            } else {
                response.sendRedirect("Login.jsp");
            }
            return;
        }

        int userId = currentUser.getUserId();

        // ========= ACTION: trả nội dung bài viết cho AJAX =========
        if ("getContent".equals(action)) {
            String idParam = request.getParameter("id");
            if (idParam == null) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write("{\"error\":\"Thiếu id\"}");
                return;
            }
            int baivietId;
            try {
                baivietId = Integer.parseInt(idParam);
            } catch (NumberFormatException e) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write("{\"error\":\"id không hợp lệ\"}");
                return;
            }

            // Lấy danh sách yêu thích của user và tìm bài tương ứng (tránh gọi DAO khác)
            ArrayList<baiviet> favs = bo.getFavoritesByUser(userId);
            baiviet found = null;
            if (favs != null) {
                for (baiviet b : favs) {
                    if (b.getBaivietId() == baivietId) {
                        found = b;
                        break;
                    }
                }
            }

            if (found == null) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write("{\"error\":\"Không tìm thấy bài\"}");
                return;
            }

            response.setContentType("text/html;charset=UTF-8");
            // Trả HTML (an toàn với nội dung; nếu nội dung chứa ký tự HTML bạn có thể escape nếu cần)
            StringBuilder html = new StringBuilder();
            html.append("<h2>").append(escapeHtml(found.getTieude())).append("</h2>");
            html.append("<p><strong>Tác giả:</strong> ").append(found.getTacgiaId()).append("</p>");
            html.append("<p style='color:gray; font-size:0.9em'>Ngày đăng: ").append(found.getTime()).append("</p>");
            html.append("<hr>");
            html.append("<div style='white-space:pre-line;'>").append(escapeHtml(found.getNoidung())).append("</div>");

            response.getWriter().write(html.toString());
            return;
        }

        // ========= ACTION: remove favorite =========
        if ("remove".equals(action)) {
            String idParam = request.getParameter("id");
            if (idParam != null) {
                try {
                    int baivietId = Integer.parseInt(idParam);
                    bo.removeFavorite(userId, baivietId);
                } catch (NumberFormatException e) {
                    // ignore or log
                }
            }
            // Sau khi xóa, redirect về chính trang danh sách
            response.sendRedirect(request.getContextPath() + "/favorite-list");
            return;
        }

        // ========= MẶC ĐỊNH: trả trang danh sách favorites =========
        request.setAttribute("favorites", bo.getFavoritesByUser(userId));
        request.getRequestDispatcher("Favorite.jsp").forward(request, response);
    }

    // Simple HTML escaper to avoid injecting raw HTML (tùy nhu cầu bạn có thể dùng thư viện)
    private String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }
}
