package model.dao;

import java.sql.*;
import java.util.ArrayList;
import model.bean.baiviet;

public class favoritedao {

    private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    // ✔ Kiểm tra bài viết đã được user yêu thích chưa
    public boolean isFavorite(int userId, int baivietId) {
        String sql = "SELECT COUNT(*) FROM favorite WHERE userId = ? AND baivietId = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, baivietId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ✔ Thêm bài viết vào yêu thích
    public boolean addFavorite(int userId, int baivietId) {
        String sql = "INSERT INTO favorite(userId, baivietId) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, baivietId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ✔ Xóa khỏi yêu thích
    public boolean removeFavorite(int userId, int baivietId) {
        String sql = "DELETE FROM favorite WHERE userId = ? AND baivietId = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, baivietId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ✔ Lấy danh sách bài viết yêu thích
    public ArrayList<baiviet> getFavoritesByUser(int userId) {

        ArrayList<baiviet> list = new ArrayList<>();

        String sql = "SELECT b.* FROM baiviet b "
                   + "JOIN favorite f ON b.baivietId = f.baivietId "
                   + "WHERE f.userId = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                baiviet bv = new baiviet();
                bv.setBaivietId(rs.getInt("baivietId"));
                bv.setTieude(rs.getString("tieude"));
                bv.setNoidung(rs.getString("noidung"));
                bv.setDanhmucid(rs.getInt("danhmucId"));
                bv.setTacgiaId(rs.getInt("tacgiaId"));
                bv.setStatus(rs.getInt("status"));
                bv.setTime(rs.getTimestamp("time"));

                list.add(bv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
