package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.bean.baiviet;

public class searchdao {
	private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    private Connection conn;
    
    public searchdao() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public ArrayList<baiviet> search(String keyword, String sortby) {
        ArrayList<baiviet> list = new ArrayList<>();
        String orderBy = "b.time DESC"; // mặc định

        if ("title".equals(sortby)) orderBy = "b.tieude ASC";

        String sql =
            "SELECT b.baivietId, b.tieude, b.noidung, b.tacgiaId, " +
            "       b.status, b.loveCount, b.danhmucId, b.time, " +
            "       u.fullname AS tacgiaName " +
            "FROM baiviet b " +
            "LEFT JOIN users u ON b.tacgiaId = u.userId " +
            "WHERE b.status = 1 AND (b.tieude LIKE ? OR b.noidung LIKE ?) " +
            "ORDER BY " + orderBy;

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                baiviet bv = new baiviet();
                bv.setBaivietId(rs.getInt("baivietId"));
                bv.setTieude(rs.getString("tieude"));
                bv.setNoidung(rs.getString("noidung"));
                bv.setTacgiaId(rs.getInt("tacgiaId"));
                bv.setTacgiaName(rs.getString("tacgiaName"));
                bv.setStatus(rs.getInt("status"));
                bv.setLoveCount(rs.getInt("loveCount"));
                bv.setDanhmucid(rs.getInt("danhmucId"));
                bv.setTime(rs.getTimestamp("time"));

                list.add(bv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
