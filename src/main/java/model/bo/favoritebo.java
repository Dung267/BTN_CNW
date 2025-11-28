package model.bo;

import java.util.ArrayList;
import model.bean.baiviet;
import model.dao.favoritedao;

public class favoritebo {

    private favoritedao dao;

    public favoritebo() {
        dao = new favoritedao();
    }

    // Kiểm tra bài viết đã được yêu thích chưa
    public boolean isFavorite(int userId, int baivietId) {
        return dao.isFavorite(userId, baivietId);
    }

    // Thêm bài viết vào danh sách yêu thích
    public boolean addFavorite(int userId, int baivietId) {
        // Có thể thêm kiểm tra trước khi thêm
        if (!dao.isFavorite(userId, baivietId)) {
            return dao.addFavorite(userId, baivietId);
        }
        return false; // Nếu đã yêu thích rồi thì không thêm
    }

    // Xóa bài viết khỏi danh sách yêu thích
    public boolean removeFavorite(int userId, int baivietId) {
        // Kiểm tra trước khi xóa
        if (dao.isFavorite(userId, baivietId)) {
            return dao.removeFavorite(userId, baivietId);
        }
        return false; // Nếu chưa yêu thích thì không xóa
    }

    // Lấy danh sách bài viết yêu thích của người dùng
    public ArrayList<baiviet> getFavoritesByUser(int userId) {
        return dao.getFavoritesByUser(userId);
    }
}
