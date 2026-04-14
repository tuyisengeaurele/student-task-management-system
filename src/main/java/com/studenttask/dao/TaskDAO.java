package com.studenttask.dao;

import java.util.List;
import com.studenttask.model.Task;

/**
 * DAO interface for task persistence operations.
 * Student ownership is enforced by pairing {@code taskId} with {@code studentId}
 * on every mutating operation.
 */
public interface TaskDAO {

    /**
     * Inserts a new task record.
     *
     * @param task the task to persist
     * @return {@code true} if the record was inserted successfully
     */
	boolean createTask(Task task);

    /**
     * Updates all mutable fields of an existing task.
     *
     * @param task the task with updated values (must carry a valid {@code taskId})
     * @return {@code true} if at least one row was affected
     */
	boolean updateTask(Task task);

    /**
     * Deletes a task, enforcing student ownership.
     *
     * @param taskId    the ID of the task to delete
     * @param studentId the ID of the student who owns the task
     * @return {@code true} if the task was deleted
     */
	boolean deleteTask(int taskId, int studentId);

    /**
     * Fetches a single task by ID, scoped to the owning student.
     *
     * @param taskId    the task's primary key
     * @param studentId the student who owns the task
     * @return the matching {@link Task}, or {@code null} if not found / not owned
     */
	Task getTaskById(int taskId, int studentId);

    /**
     * Returns all tasks belonging to the given student.
     *
     * @param studentId the student's user ID
     * @return list of tasks; never {@code null}
     */
	List<Task> getTasksByStudent(int studentId);

    /**
     * Returns tasks filtered by status and/or priority.
     * Pass {@code null} or an empty string to skip a filter dimension.
     *
     * @param studentId the student's user ID
     * @param status    optional status filter ({@code "PENDING"} or {@code "COMPLETED"})
     * @param priority  optional priority filter ({@code "LOW"}, {@code "MEDIUM"}, {@code "HIGH"})
     * @return filtered list of tasks; never {@code null}
     */
	List<Task> getTasksByFilter(int studentId, String status, String priority);

    /**
     * Transitions a task's status to {@code COMPLETED} and records the completion time.
     *
     * @param taskId    the task to mark as completed
     * @param studentId the student who owns the task
     * @return {@code true} if the update succeeded
     */
	boolean markTaskCompleted(int taskId, int studentId);
}
