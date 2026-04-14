package com.studenttask.service;

import java.util.List;

import com.studenttask.dao.AdvisorDAO;
import com.studenttask.dao.UserDAO;
import com.studenttask.dao.impl.AdvisorDAOImpl;
import com.studenttask.dao.impl.UserDAOImpl;
import com.studenttask.model.TaskSummary;
import com.studenttask.model.User;
import com.studenttask.util.ServiceResult;

/**
 * Service layer for advisor-student management.
 */
public class AdvisorService {

	private final AdvisorDAO advisorDAO = new AdvisorDAOImpl();
	private final UserDAO userDAO = new UserDAOImpl();

	public List<TaskSummary> getAssignedStudentSummaries(int advisorId) {
		return advisorDAO.getAssignedStudentSummaries(advisorId);
	}

	public List<User> getAllAdvisors() {
		return userDAO.getUsersByRole("ADVISOR");
	}

	public List<User> getAllStudents() {
		return userDAO.getUsersByRole("STUDENT");
	}

	public ServiceResult<Void> assignStudentToAdvisor(int advisorId, int studentId) {
		if (advisorId <= 0 || studentId <= 0) {
			return ServiceResult.failure("Invalid advisor or student selection.");
		}
		boolean success = advisorDAO.assignStudentToAdvisor(advisorId, studentId);
		return success ? ServiceResult.success("Student assigned successfully.", null)
				: ServiceResult.failure("Assignment failed. The student may already be assigned to this advisor.");
	}
}
