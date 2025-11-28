package model.dao;

import java.sql.*;
import java.util.ArrayList;
import model.bean.Comment;

public class CommentDAO {
	private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian?useUnicode=true&characterEncoding=utf8";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    public void addComment(Comment c) {
        String sql = "INSERT INTO comment(baivietId, userId, content) VALUES(?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            ps.setInt(1, c.getBaivietId());
            ps.setInt(2, c.getUserId());
            ps.setString(3, c.getContent());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
    public ArrayList<Comment> getCommentsByBaiviet(int baivietId) {
        ArrayList<Comment> list = new ArrayList<>();
        String sql = "SELECT c.*, u.fullname FROM comment c LEFT JOIN users u ON c.userId = u.userId WHERE baivietId=? ORDER BY time ASC";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            ps.setInt(1, baivietId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Comment c = new Comment();
                    c.setCommentId(rs.getInt("commentId"));
                    c.setBaivietId(rs.getInt("baivietId"));
                    c.setUserId(rs.getInt("userId"));
                    c.setContent(rs.getString("content"));
                    c.setTime(rs.getTimestamp("time"));
                    c.setUsername(rs.getString("fullname")); // tên người comment
                    list.add(c);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
