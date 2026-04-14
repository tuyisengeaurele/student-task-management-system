package com.studenttask.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.studenttask.dao.AdvisorDAO;
import com.studenttask.model.TaskSummary;
import com.studenttask.util.DBConnection;

/**
 * JDBC implementation of AdvisorDAO. Reads aggregated student data from the
 * vw_student_task_summary view.
 */
public class AdvisorDAOImpl implements AdvisorDAO {

	@Override
	public boolean assignStudentToAdvisor(int advisorId, int studentId) {
		String sql = "INSERT INTO advisor_student_map (advisor_id, student_id) VALUES (?, ?)";
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, advisorId);
			ps.setInt(2, studentId);
			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<TaskSummary> getAssignedStudentSummaries(int advisorId) {
		String sql = "SELECT v.* FROM vw_student_task_summary v "
				+ "JOIN advisor_student_map asm ON v.student_id = asm.student_id " + "WHERE asm.advisor_id = ?";

		List<TaskSummary> summaries = new ArrayList<>();
		try (Connection conn = DBConnection.getInstance().getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, advisorId);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				TaskSummary s = new TaskSummary();
				s.setStudentId(rs.getInt("student_id"));
				s.setFullName(rs.getString("full_name"));
				s.setUniversityEmail(rs.getString("university_email"));
				s.setTotalTasks(rs.getInt("total_tasks"));
				s.setCompletedTasks(rs.getInt("completed_tasks"));
				s.setPendingTasks(rs.getInt("pending_tasks"));
				s.setOverdueTasks(rs.getInt("overdue_tasks"));
				summaries.add(s);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return summaries;
	}
}
