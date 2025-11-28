package model.dao;

import model.bean.baiviet; 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class processupdatedao {
    
    private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    
    public boolean updateBaiViet(baiviet bv) {
        Connection conn = null;
        PreparedStatement ps = null;
        boolean result = false;

        String sql = "UPDATE baiviet SET tieude = ?, noidung = ? WHERE baivietId = ?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            ps = conn.prepareStatement(sql);
            
            ps.setString(1, bv.getTieude());
            ps.setString(2, bv.getNoidung());
            ps.setInt(3, bv.getBaivietId());
            
            int rowAffected = ps.executeUpdate();
            if (rowAffected > 0) {
                result = true;
            }

        } catch (Exception e) {
            System.err.println("DAO Error in updateBaiViet: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }

        return result;
    }
}