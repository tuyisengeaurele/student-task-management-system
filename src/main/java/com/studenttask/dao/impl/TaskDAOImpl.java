package com.studenttask.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.studenttask.dao.TaskDAO;
import com.studenttask.model.Task;
import com.studenttask.util.DBConnection;

/**
 * JDBC implementation of TaskDAO. Dynamic filter query is built safely using
 * parameterized placeholders.
 */
public class TaskDAOImpl implements TaskDAO {

	@Override
	public boolean createTask(Task task) {
		String sql = "INSERT INTO tasks (student_id, title, description, due_date, priority, status) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, task.getStudentId());
			ps.setString(2, task.getTitle());
			ps.setString(3, task.getDescription());
			ps.setTimestamp(4, task.getDueDate());
			ps.setString(5, task.getPriority());
			ps.setString(6, task.getStatus());
			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean updateTask(Task task) {
		String sql = "UPDATE tasks SET title=?, description=?, due_date=?, priority=? "
				+ "WHERE task_id=? AND student_id=?";
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, task.getTitle());
			ps.setString(2, task.getDescription());
			ps.setTimestamp(3, task.getDueDate());
			ps.setString(4, task.getPriority());
			ps.setInt(5, task.getTaskId());
			ps.setInt(6, task.getStudentId());
			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteTask(int taskId, int studentId) {
		String sql = "DELETE FROM tasks WHERE task_id=? AND student_id=?";
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, taskId);
			ps.setInt(2, studentId);
			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public Task getTaskById(int taskId, int studentId) {
		String sql = "SELECT * FROM tasks WHERE task_id=? AND student_id=?";
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, taskId);
			ps.setInt(2, studentId);
			ResultSet rs = ps.executeQuery();
			if (rs.next())
				return mapRow(rs);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Task> getTasksByStudent(int studentId) {
		String sql = "SELECT * FROM tasks WHERE student_id=? ORDER BY due_date ASC";
		List<Task> tasks = new ArrayList<>();
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, studentId);
			ResultSet rs = ps.executeQuery();
			while (rs.next())
				tasks.add(mapRow(rs));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return tasks;
	}

	@Override
	public List<Task> getTasksByFilter(int studentId, String status, String priority) {
		StringBuilder sql = new StringBuilder("SELECT * FROM tasks WHERE student_id=?");
		boolean hasStatus = status != null && !status.trim().isEmpty();
		boolean hasPriority = priority != null && !priority.trim().isEmpty();

		if (hasStatus)
			sql.append(" AND status=?");
		if (hasPriority)
			sql.append(" AND priority=?");
		sql.append(" ORDER BY due_date ASC");

		List<Task> tasks = new ArrayList<>();
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql.toString())) {

			int idx = 1;
			ps.setInt(idx++, studentId);
			if (hasStatus)
				ps.setString(idx++, status);
			if (hasPriority)
				ps.setString(idx++, priority);

			ResultSet rs = ps.executeQuery();
			while (rs.next())
				tasks.add(mapRow(rs));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return tasks;
	}

	@Override
	public boolean markTaskCompleted(int taskId, int studentId) {
		String sql = "UPDATE tasks SET status='COMPLETED', completed_at=NOW() " + "WHERE task_id=? AND student_id=?";
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, taskId);
			ps.setInt(2, studentId);
			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	private Task mapRow(ResultSet rs) throws Exception {
		return Task.builder().taskId(rs.getInt("task_id")).studentId(rs.getInt("student_id"))
				.title(rs.getString("title")).description(rs.getString("description"))
				.dueDate(rs.getTimestamp("due_date")).priority(rs.getString("priority")).status(rs.getString("status"))
				.completedAt(rs.getTimestamp("completed_at")).createdAt(rs.getTimestamp("created_at"))
				.updatedAt(rs.getTimestamp("updated_at")).build();
	}
}
