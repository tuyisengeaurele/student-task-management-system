package com.studenttask.model;

import java.sql.Timestamp;

/**
 * Model representing a student academic task. Uses the Builder pattern for
 * convenient object construction.
 */
public class Task {
	private int taskId;
	private int studentId;
	private String title;
	private String description;
	private Timestamp dueDate;
	private String priority; // LOW | MEDIUM | HIGH
	private String status; // PENDING | COMPLETED
	private Timestamp completedAt;
	private Timestamp createdAt;
	private Timestamp updatedAt;

	public Task() {
	}

	public Task(int taskId, int studentId, String title, String description, Timestamp dueDate, String priority,
			String status, Timestamp completedAt, Timestamp createdAt, Timestamp updatedAt) {
		this.taskId = taskId;
		this.studentId = studentId;
		this.title = title;
		this.description = description;
		this.dueDate = dueDate;
		this.priority = priority;
		this.status = status;
		this.completedAt = completedAt;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	/** Builder pattern for Task construction. */
	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private final Task task = new Task();

		public Builder taskId(int v) {
			task.taskId = v;
			return this;
		}

		public Builder studentId(int v) {
			task.studentId = v;
			return this;
		}

		public Builder title(String v) {
			task.title = v;
			return this;
		}

		public Builder description(String v) {
			task.description = v;
			return this;
		}

		public Builder dueDate(Timestamp v) {
			task.dueDate = v;
			return this;
		}

		public Builder priority(String v) {
			task.priority = v;
			return this;
		}

		public Builder status(String v) {
			task.status = v;
			return this;
		}

		public Builder completedAt(Timestamp v) {
			task.completedAt = v;
			return this;
		}

		public Builder createdAt(Timestamp v) {
			task.createdAt = v;
			return this;
		}

		public Builder updatedAt(Timestamp v) {
			task.updatedAt = v;
			return this;
		}

		public Task build() {
			return task;
		}
	}

	public int getTaskId() {
		return taskId;
	}

	public void setTaskId(int taskId) {
		this.taskId = taskId;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String desc) {
		this.description = desc;
	}

	public Timestamp getDueDate() {
		return dueDate;
	}

	public void setDueDate(Timestamp dueDate) {
		this.dueDate = dueDate;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Timestamp getCompletedAt() {
		return completedAt;
	}

	public void setCompletedAt(Timestamp t) {
		this.completedAt = t;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp t) {
		this.createdAt = t;
	}

	public Timestamp getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Timestamp t) {
		this.updatedAt = t;
	}
}
