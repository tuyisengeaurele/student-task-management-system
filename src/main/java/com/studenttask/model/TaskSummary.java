package com.studenttask.model;

/**
 * Read-only model holding aggregated task statistics for a single student.
 * Populated from the vw_student_task_summary database view.
 */
public class TaskSummary {
	private int studentId;
	private String fullName;
	private String universityEmail;
	private int totalTasks;
	private int completedTasks;
	private int pendingTasks;
	private int overdueTasks;

	public TaskSummary() {
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getUniversityEmail() {
		return universityEmail;
	}

	public void setUniversityEmail(String email) {
		this.universityEmail = email;
	}

	public int getTotalTasks() {
		return totalTasks;
	}

	public void setTotalTasks(int totalTasks) {
		this.totalTasks = totalTasks;
	}

	public int getCompletedTasks() {
		return completedTasks;
	}

	public void setCompletedTasks(int completedTasks) {
		this.completedTasks = completedTasks;
	}

	public int getPendingTasks() {
		return pendingTasks;
	}

	public void setPendingTasks(int pendingTasks) {
		this.pendingTasks = pendingTasks;
	}

	public int getOverdueTasks() {
		return overdueTasks;
	}

	public void setOverdueTasks(int overdueTasks) {
		this.overdueTasks = overdueTasks;
	}
}
