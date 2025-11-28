package model.dao;

import model.bean.user; 
import java.sql.*;

public class checkregisterdao {

    private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian"; 
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";

    public boolean checkUsernameExists(String username) {
        boolean exists = false;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try {
            Class.forName(DB_DRIVER);
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            String sql = "SELECT username FROM Users WHERE username = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();

            if (rs.next()) {
                exists = true; 
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {e.printStackTrace();}
            try { if (ps != null) ps.close(); } catch (SQLException e) {e.printStackTrace();}
            try { if (conn != null) conn.close(); } catch (SQLException e) {e.printStackTrace();}
        }

        return exists;
    }

    public boolean insertUser(user newUser) {
        boolean success = false;
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            Class.forName(DB_DRIVER);
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            String sql = "INSERT INTO Users (username, password, fullname, role, isActive) VALUES (?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            
            ps.setString(1, newUser.getUsername());
            ps.setString(2, newUser.getPassword()); 
            ps.setString(3, newUser.getFullname());
            ps.setInt(4, newUser.getRole());
            ps.setBoolean(5, newUser.isActive());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                success = true; 
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (SQLException e) {e.printStackTrace();}
            try { if (conn != null) conn.close(); } catch (SQLException e) {e.printStackTrace();}
        }

        return success;
    }
}