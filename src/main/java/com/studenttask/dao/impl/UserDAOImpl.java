package com.studenttask.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.studenttask.dao.UserDAO;
import com.studenttask.model.User;
import com.studenttask.util.DBConnection;

/**
 * JDBC implementation of UserDAO. All queries use PreparedStatements to prevent
 * SQL injection.
 */
public class UserDAOImpl implements UserDAO {

	@Override
	public boolean registerUser(User user) {
		String sql = "INSERT INTO users (full_name, university_email, password_hash, role, is_active) "
				+ "VALUES (?, ?, ?, ?, ?)";
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, user.getFullName());
			ps.setString(2, user.getUniversityEmail());
			ps.setString(3, user.getPasswordHash());
			ps.setString(4, user.getRole());
			ps.setBoolean(5, user.isActive());
			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public User findByEmail(String email) {
		String sql = "SELECT * FROM users WHERE university_email = ?";
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			if (rs.next())
				return mapRow(rs);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public User findById(int userId) {
		String sql = "SELECT * FROM users WHERE user_id = ?";
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, userId);
			ResultSet rs = ps.executeQuery();
			if (rs.next())
				return mapRow(rs);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<User> getUsersByRole(String role) {
		String sql = "SELECT * FROM users WHERE role = ? ORDER BY full_name ASC";
		List<User> users = new ArrayList<>();
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, role);
			ResultSet rs = ps.executeQuery();
			while (rs.next())
				users.add(mapRow(rs));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return users;
	}

	private User mapRow(ResultSet rs) throws Exception {
		User user = new User();
		user.setUserId(rs.getInt("user_id"));
		user.setFullName(rs.getString("full_name"));
		user.setUniversityEmail(rs.getString("university_email"));
		user.setPasswordHash(rs.getString("password_hash"));
		user.setRole(rs.getString("role"));
		user.setActive(rs.getBoolean("is_active"));
		user.setCreatedAt(rs.getTimestamp("created_at"));
		user.setUpdatedAt(rs.getTimestamp("updated_at"));
		return user;
	}
}
