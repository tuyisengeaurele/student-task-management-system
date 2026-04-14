package com.studenttask.factory;

import com.studenttask.strategy.AdminRedirectStrategy;
import com.studenttask.strategy.AdvisorRedirectStrategy;
import com.studenttask.strategy.LoginRedirectStrategy;
import com.studenttask.strategy.StudentRedirectStrategy;

/**
 * Factory that selects the correct LoginRedirectStrategy for a given user role.
 * Implements the Factory + Strategy design pattern combination.
 */
public class RedirectStrategyFactory {

	private RedirectStrategyFactory() {
	}

	public static LoginRedirectStrategy getStrategy(String role) {
		if ("ADMIN".equalsIgnoreCase(role))
			return new AdminRedirectStrategy();
		if ("ADVISOR".equalsIgnoreCase(role))
			return new AdvisorRedirectStrategy();
		return new StudentRedirectStrategy();
	}
}
