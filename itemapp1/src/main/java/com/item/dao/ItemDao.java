package com.item.dao;

import com.item.entity.Item;
import com.item.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemDao {

    // 查询所有物品
    public List<Item> findAll() {
        List<Item> list = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        try {
            conn = DBUtil.getConnection();
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id,name,type,contact,publish_date FROM items");
            while (rs.next()) {
                list.add(new Item(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("type"),
                    rs.getString("contact"),
                    rs.getString("publish_date")
                ));
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeQuietly(stmt);
            DBUtil.close(conn);
        }
        return list;
    }

    // 添加物品
    public int insert(Item item) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO items (name,type,contact,publish_date) VALUES (?,?,?,?)";
            pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, item.getName());
            pstmt.setString(2, item.getType());
            pstmt.setString(3, item.getContact());
            pstmt.setString(4, item.getPublishDate());
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                ResultSet keys = pstmt.getGeneratedKeys();
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeQuietly(pstmt);
            DBUtil.close(conn);
        }
        return -1;
    }

    // 更新物品
    public boolean update(Item item) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "UPDATE items SET name=?,type=?,contact=?,publish_date=? WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, item.getName());
            pstmt.setString(2, item.getType());
            pstmt.setString(3, item.getContact());
            pstmt.setString(4, item.getPublishDate());
            pstmt.setInt(5, item.getId());
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            closeQuietly(pstmt);
            DBUtil.close(conn);
        }
    }

    // 删除物品
    public boolean delete(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "DELETE FROM items WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            closeQuietly(pstmt);
            DBUtil.close(conn);
        }
    }

    private void closeQuietly(Statement stmt) {
        if (stmt != null) {
            try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}
