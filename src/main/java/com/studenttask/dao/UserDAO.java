package com.studenttask.dao;

import java.util.List;
import com.studenttask.model.User;

/**
 * DAO interface for user persistence operations.
 * All implementations must use PreparedStatements to prevent SQL injection.
 */
public interface UserDAO {

    /**
     * Persists a new user to the database.
     *
     * @param user the user to register (password must already be hashed)
     * @return {@code true} if the record was inserted successfully
     */
	boolean registerUser(User user);

    /**
     * Looks up a user by their university email address.
     *
     * @param email the university email to search for
     * @return the matching {@link User}, or {@code null} if not found
     */
	User findByEmail(String email);

    /**
     * Retrieves a user by their primary key.
     *
     * @param userId the user's unique identifier
     * @return the matching {@link User}, or {@code null} if not found
     */
	User findById(int userId);

    /**
     * Returns all active users who hold the specified role.
     *
     * @param role one of {@code "STUDENT"}, {@code "ADVISOR"}, or {@code "ADMIN"}
     * @return a list of matching users; never {@code null}
     */
	List<User> getUsersByRole(String role);
}