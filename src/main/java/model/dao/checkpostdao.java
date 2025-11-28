package model.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.lang.ClassNotFoundException; 

public class checkpostdao {
    private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

	public boolean updateBaiVietStatus(int baivietId, int newStatus) {
        Connection conn = null;
        PreparedStatement ps = null;
        boolean result = false;

        String sql = "UPDATE baiviet SET status = ? WHERE baivietId = ?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            
            ps = conn.prepareStatement(sql);
            ps.setInt(1, newStatus);
            ps.setInt(2, baivietId);
            
            int rowAffected = ps.executeUpdate();
            if (rowAffected > 0) {
                result = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (Exception e) {
             e.printStackTrace();
        } finally {
             try { 
                 if (ps != null) ps.close(); 
             } catch (SQLException e) {
                 e.printStackTrace();
             }
             try { 
                 if (conn != null) conn.close(); 
             } catch (SQLException e) {
                 e.printStackTrace();
             }
        }

        return result;
    }
}