package com.studenttask.util;

/**
 * Stateless utility class for common input validation.
 */
public class ValidationUtil {

	private ValidationUtil() {
	}

	public static boolean isNullOrEmpty(String value) {
		return value == null || value.trim().isEmpty();
	}

	public static boolean isValidUniversityEmail(String email) {
		return email != null && email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
	}

	public static boolean isValidPriority(String priority) {
		return priority != null && (priority.equalsIgnoreCase("LOW") || priority.equalsIgnoreCase("MEDIUM")
				|| priority.equalsIgnoreCase("HIGH"));
	}

	public static boolean isValidStatus(String status) {
		return status != null && (status.equalsIgnoreCase("PENDING") || status.equalsIgnoreCase("COMPLETED"));
	}
}
