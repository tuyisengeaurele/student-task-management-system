package com.studenttask.strategy;

/** Redirects authenticated advisors to their student summary page. */
public class AdvisorRedirectStrategy implements LoginRedirectStrategy {
	@Override
	public String getRedirectPath() {
		return "/advisor-summary";
	}
}
