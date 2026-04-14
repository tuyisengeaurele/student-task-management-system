package com.studenttask.service;

import com.studenttask.dao.UserDAO;
import com.studenttask.dao.impl.UserDAOImpl;
import com.studenttask.model.User;
import com.studenttask.util.PasswordUtil;
import com.studenttask.util.ServiceResult;
import com.studenttask.util.ValidationUtil;

/**
 * Service layer for authentication and user registration. Applies business
 * rules before delegating to the UserDAO.
 */
public class AuthService {

	private final UserDAO userDAO = new UserDAOImpl();

	/**
	 * Registers a new user after validating all inputs.
	 *
	 * @param fullName display name
	 * @param email    university email (must be unique)
	 * @param password plain-text password (will be BCrypt-hashed)
	 * @param role     STUDENT | ADVISOR | ADMIN
	 */
	public ServiceResult<User> register(String fullName, String email, String password, String role) {
		if (ValidationUtil.isNullOrEmpty(fullName) || ValidationUtil.isNullOrEmpty(email)
				|| ValidationUtil.isNullOrEmpty(password)) {
			return ServiceResult.failure("All fields are required.");
		}

		if (!ValidationUtil.isValidUniversityEmail(email)) {
			return ServiceResult.failure("Invalid email format.");
		}

		if (userDAO.findByEmail(email) != null) {
			return ServiceResult.failure("An account with this email already exists.");
		}

		User user = new User();
		user.setFullName(fullName);
		user.setUniversityEmail(email);
		user.setPasswordHash(PasswordUtil.hashPassword(password));
		user.setRole(ValidationUtil.isNullOrEmpty(role) ? "STUDENT" : role);
		user.setActive(true);

		boolean saved = userDAO.registerUser(user);
		return saved ? ServiceResult.success("Registration successful.", user)
				: ServiceResult.failure("Registration failed. Please try again.");
	}

	/**
	 * Authenticates a user by email and password.
	 *
	 * @return the User on success, or null on failure
	 */
	public User login(String email, String password) {
		if (ValidationUtil.isNullOrEmpty(email) || ValidationUtil.isNullOrEmpty(password)) {
			return null;
		}
		User user = userDAO.findByEmail(email);
		if (user == null || !user.isActive())
			return null;

		return PasswordUtil.checkPassword(password, user.getPasswordHash()) ? user : null;
	}
}
