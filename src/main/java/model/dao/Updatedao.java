package model.dao;
import model.bean.baiviet; 
import java.sql.*;
import java.util.ArrayList;

public class Updatedao {
	private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    
    public baiviet getBaiVietById(int id) {
        baiviet bv = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql = "SELECT baivietId, tieude, noidung FROM baiviet WHERE baivietId = ?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            ps = conn.prepareStatement(sql);
            
            ps.setInt(1, id); 
            
            rs = ps.executeQuery();
            if (rs.next()) {
                bv = new baiviet();
                
                bv.setBaivietId(rs.getInt("baivietId")); 
                bv.setTieude(rs.getString("tieude"));
                bv.setNoidung(rs.getString("noidung"));
                
            }

        } catch (Exception e) {
            System.err.println("DAO Error in getBaiVietById: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (ps != null) ps.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }

        return bv;
    }
}