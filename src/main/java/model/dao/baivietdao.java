
package model.dao;

import model.bean.baiviet; 
import java.sql.*;
import java.util.ArrayList;

public class baivietdao {
    
    private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    
    public ArrayList<baiviet> getAllBaiViet() {
        ArrayList<baiviet> baiVietList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            String sql = "SELECT baivietId, tieude, noidung, tacgiaId, status, loveCount, danhmucId, time FROM baiviet WHERE (status = '0' OR status = '2')";

            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            System.out.println("QUERY RUN");

            while (rs.next()) {
            	baiviet bv = new baiviet();
                
                bv.setBaivietId(rs.getInt("baivietId")); 
                bv.setTieude(rs.getString("tieude"));
                bv.setNoidung(rs.getString("noidung"));
                bv.setTacgiaId(rs.getInt("tacgiaId"));
                bv.setStatus(rs.getInt("status"));
                
                int danhmucidValue = rs.getInt("danhmucId");
                if (rs.wasNull()) {
                    bv.setDanhmucid(null);
                } else {
                    bv.setDanhmucid(danhmucidValue);
                }
                
                Timestamp timeValue = rs.getTimestamp("time");
                if (rs.wasNull()) {
                    bv.setTime(null);
                } else {
                    bv.setTime(timeValue);
                }
                
                baiVietList.add(bv);
                System.out.println("Bài viết được tải: " + rs.getString("tieude") + ", Status: " + rs.getInt("status"));
            }
            System.out.println("Tổng số bài viết được DAO tải: " + baiVietList.size());
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("DAO error: " + e.getMessage());

        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (ps != null) ps.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }
        return baiVietList;
    }

    public ArrayList<baiviet> getBaiVietByAuthorId(int authorId) {
        ArrayList<baiviet> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql = "SELECT baivietId, tieude, noidung, tacgiaId, status, loveCount, danhmucId, time "
                   + "FROM baiviet WHERE tacgiaId = ? AND (status = '0' OR status = '2')"; 

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            ps = conn.prepareStatement(sql);
            ps.setInt(1, authorId); 
            rs = ps.executeQuery();
            System.out.println("QUERY RUN for AuthorId: " + authorId);

            while (rs.next()) {
                baiviet bv = new baiviet();

                bv.setBaivietId(rs.getInt("baivietId")); 
                bv.setTieude(rs.getString("tieude"));
                bv.setNoidung(rs.getString("noidung"));
                bv.setTacgiaId(rs.getInt("tacgiaId"));
                bv.setStatus(rs.getInt("status"));
                int danhmucidValue = rs.getInt("danhmucId");
                if (rs.wasNull()) {
                    bv.setDanhmucid(null);
                } else {
                    bv.setDanhmucid(danhmucidValue);
                }
                
                Timestamp timeValue = rs.getTimestamp("time");
                if (rs.wasNull()) {
                    bv.setTime(null);
                } else {
                    bv.setTime(timeValue);
                }
                
                list.add(bv);
                System.out.println("Bài viết tác giả " + authorId + " được tải: " + rs.getString("tieude"));
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("DAO error (getBaiVietByAuthorId): " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (ps != null) ps.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }

        return list;
    }
}