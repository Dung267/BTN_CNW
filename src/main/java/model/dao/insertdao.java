package model.dao;

import model.bean.danhmuc;
import java.sql.*;
import java.util.ArrayList;

public class insertdao {

    private static final String DB_URL = "jdbc:mysql://localhost:3307/gthoian";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    public ArrayList<danhmuc> getAllDanhMuc() {
        ArrayList<danhmuc> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            String sql = "SELECT danhmucId, title FROM danhmuc";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
            	danhmuc dm = new danhmuc();
                dm.setDanhmucId(rs.getInt("danhmucId"));
                dm.setTitle(rs.getString("title"));

                list.add(dm);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) {}
            try { if (ps != null) ps.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }

        return list;
    }
}
