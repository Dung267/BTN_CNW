package model.dao;

import model.bean.user; 
import java.sql.*;

public class checklogindao {

    private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    public user checkLoginDao(String username, String rawPassword) {
        
        user user = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            String sql = "SELECT * FROM Users WHERE username=? AND password=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, rawPassword); 
            rs = ps.executeQuery();

            if (rs.next()) {
                user = new user();
                user.setUserId(rs.getInt("userId"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password")); 
                user.setFullname(rs.getString("fullname"));
                user.setRole(rs.getInt("role")); 
                user.setActive(rs.getBoolean("isActive"));
                user.setActiontime(rs.getInt("actiontime"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {e.printStackTrace();}
            try { if (ps != null) ps.close(); } catch (SQLException e) {e.printStackTrace();}
            try { if (conn != null) conn.close(); } catch (SQLException e) {e.printStackTrace();}
        }

        return user; 
    }
    
}