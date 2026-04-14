package com.studenttask.dao;

import java.util.List;
import com.studenttask.model.TaskSummary;

/**
 * DAO interface for advisor-student relationship operations.
 * Manages the {@code advisor_students} join table and associated summary queries.
 */
public interface AdvisorDAO {

    /**
     * Creates an advisor-student relationship record.
     *
     * @param advisorId the advisor's user ID
     * @param studentId the student's user ID
     * @return {@code true} if the assignment was persisted successfully
     */
	boolean assignStudentToAdvisor(int advisorId, int studentId);

    /**
     * Aggregates task statistics for every student assigned to the given advisor.
     *
     * @param advisorId the advisor's user ID
     * @return list of {@link TaskSummary} objects, one per assigned student; never {@code null}
     */
	List<TaskSummary> getAssignedStudentSummaries(int advisorId);
}
