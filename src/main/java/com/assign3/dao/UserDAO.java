package com.assign3.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.assign3.model.User;
import com.assign3.util.DBUtil;

/**
 * DAO = Data Access Object
 * All SQL queries stay here (clean separation).
 *
 * Requirement:
 * - create 2 methods: insert + select using PreparedStatement
 * - also show CRUD operations (we include create/read/update/delete)
 */
public class UserDAO {

    // ============ CREATE (INSERT) ============
    public boolean insertUser(User u) throws Exception {
        String sql = "INSERT INTO users (username, password_hash, mobile, email) VALUES (?, ?, ?, ?)";

        // try-with-resources auto closes connection + statement
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // PreparedStatement prevents SQL injection and is required by assignment
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPasswordHash());
            ps.setString(3, u.getMobile());
            ps.setString(4, u.getEmail());

            int rows = ps.executeUpdate();
            return rows > 0;
        }
    }

    // ============ READ (SELECT ALL) ============
    public List<User> getAllUsers() throws Exception {
        String sql = "SELECT id, username, password_hash, mobile, email FROM users ORDER BY id DESC";
        List<User> list = new ArrayList<>();

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setPasswordHash(rs.getString("password_hash"));
                u.setMobile(rs.getString("mobile"));
                u.setEmail(rs.getString("email"));
                list.add(u);
            }
        }
        return list;
    }

    // ============ READ (SELECT BY ID) ============
    public User getUserById(int id) throws Exception {
        String sql = "SELECT id, username, password_hash, mobile, email FROM users WHERE id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setUsername(rs.getString("username"));
                    u.setPasswordHash(rs.getString("password_hash"));
                    u.setMobile(rs.getString("mobile"));
                    u.setEmail(rs.getString("email"));
                    return u;
                }
            }
        }
        return null;
    }

    // ============ UPDATE ============
    public boolean updateUserEmail(int id, String newEmail) throws Exception {
        String sql = "UPDATE users SET email = ? WHERE id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newEmail);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    // ============ DELETE ============
    public boolean deleteUser(int id) throws Exception {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
