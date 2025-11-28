package model.dao;

import model.bean.baiviet; 
import java.sql.*;
import java.util.ArrayList;

public class communicationdao {
    private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    private Connection conn;
    
    public communicationdao() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public ArrayList<baiviet> getBaiVietByStatus(int status) {
        ArrayList<baiviet> list = new ArrayList<>();
        String sql =
            "SELECT b.baivietId, b.tieude, b.noidung, b.tacgiaId, " +
            "       b.status, b.loveCount, b.danhmucId, b.time, " +
            "       u.fullname AS tacgiaName " +
            "FROM baiviet b " +
            "LEFT JOIN users u ON b.tacgiaId = u.userId " +
            "WHERE b.status = ? " +
            "ORDER BY b.time DESC";

        try (
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, status);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    baiviet bv = new baiviet();
                    bv.setBaivietId(rs.getInt("baivietId"));
                    bv.setTieude(rs.getString("tieude"));
                    bv.setNoidung(rs.getString("noidung"));
                    bv.setTacgiaId(rs.getInt("tacgiaId"));
                    bv.setTacgiaName(rs.getString("tacgiaName")); // Lấy tên tác giả
                    bv.setStatus(rs.getInt("status"));
                    bv.setLoveCount(rs.getInt("loveCount"));

                    int danhmucVal = rs.getInt("danhmucId");
                    if (!rs.wasNull()) bv.setDanhmucid(danhmucVal);

                    Timestamp timeVal = rs.getTimestamp("time");
                    if (!rs.wasNull()) bv.setTime(timeVal);

                    list.add(bv);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}