package com.studenttask.service;

import java.sql.Timestamp;
import java.util.List;

import com.studenttask.dao.TaskDAO;
import com.studenttask.dao.impl.TaskDAOImpl;
import com.studenttask.model.Task;
import com.studenttask.util.ServiceResult;
import com.studenttask.util.ValidationUtil;

/**
 * Service layer for all task lifecycle operations. Validates input and
 * delegates persistence to TaskDAO.
 */
public class TaskService {

	private final TaskDAO taskDAO = new TaskDAOImpl();

	public ServiceResult<Task> createTask(int studentId, String title, String description, String dueDateTime,
			String priority) {
		if (ValidationUtil.isNullOrEmpty(title) || ValidationUtil.isNullOrEmpty(dueDateTime)) {
			return ServiceResult.failure("Title and due date are required.");
		}
		if (!ValidationUtil.isValidPriority(priority)) {
			return ServiceResult.failure("Invalid priority value.");
		}
		try {
			Timestamp dueDate = Timestamp.valueOf(dueDateTime.replace("T", " ") + ":00");
			Task task = Task.builder().studentId(studentId).title(title).description(description).dueDate(dueDate)
					.priority(priority.toUpperCase()).status("PENDING").build();

			boolean created = taskDAO.createTask(task);
			return created ? ServiceResult.success("Task created successfully.", task)
					: ServiceResult.failure("Failed to save task.");

		} catch (IllegalArgumentException e) {
			return ServiceResult.failure("Invalid date/time format.");
		}
	}

	public ServiceResult<Task> updateTask(int taskId, int studentId, String title, String description,
			String dueDateTime, String priority) {
		if (ValidationUtil.isNullOrEmpty(title) || ValidationUtil.isNullOrEmpty(dueDateTime)) {
			return ServiceResult.failure("Title and due date are required.");
		}
		if (!ValidationUtil.isValidPriority(priority)) {
			return ServiceResult.failure("Invalid priority value.");
		}
		try {
			Timestamp dueDate = Timestamp.valueOf(dueDateTime.replace("T", " ") + ":00");
			Task task = Task.builder().taskId(taskId).studentId(studentId).title(title).description(description)
					.dueDate(dueDate).priority(priority.toUpperCase()).build();

			boolean updated = taskDAO.updateTask(task);
			return updated ? ServiceResult.success("Task updated successfully.", task)
					: ServiceResult.failure("Failed to update task.");

		} catch (IllegalArgumentException e) {
			return ServiceResult.failure("Invalid date/time format.");
		}
	}

	public ServiceResult<Void> deleteTask(int taskId, int studentId) {
		boolean deleted = taskDAO.deleteTask(taskId, studentId);
		return deleted ? ServiceResult.success("Task deleted successfully.", null)
				: ServiceResult.failure("Failed to delete task.");
	}

	public ServiceResult<Void> markTaskCompleted(int taskId, int studentId) {
		boolean updated = taskDAO.markTaskCompleted(taskId, studentId);
		return updated ? ServiceResult.success("Task marked as completed.", null)
				: ServiceResult.failure("Failed to complete task.");
	}

	public List<Task> getTasksByStudent(int studentId) {
		return taskDAO.getTasksByStudent(studentId);
	}

	public List<Task> getTasksByFilter(int studentId, String status, String priority) {
		return taskDAO.getTasksByFilter(studentId, status, priority);
	}

	public Task getTaskById(int taskId, int studentId) {
		return taskDAO.getTaskById(taskId, studentId);
	}
}
