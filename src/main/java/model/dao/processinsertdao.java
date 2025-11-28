package model.dao;

import model.bean.baiviet; // Giả định Bean là BaiViet, bạn đổi tên thành baiviet nếu cần
import java.sql.*;

public class processinsertdao { 
    
    private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    public boolean insertBaiViet(baiviet baiViet) {
        Connection conn = null;
        PreparedStatement ps = null;
        String sql = "INSERT INTO baiviet (tieude, tacgiaId, danhmucid, noidung, status) VALUES (?, ?, ?, ?, ?)";
        int result = 0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            ps = conn.prepareStatement(sql);

            ps.setString(1, baiViet.getTieude());
            ps.setInt(2, baiViet.getTacgiaId()); 
            ps.setInt(3, baiViet.getDanhmucid()); 
            ps.setString(4, baiViet.getNoidung());
            ps.setInt(5, baiViet.getStatus()); 

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            try { if (ps != null) ps.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }
        
        return result > 0;
    }
}