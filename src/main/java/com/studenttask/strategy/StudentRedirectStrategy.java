package com.studenttask.strategy;

/** Redirects authenticated students to their task dashboard. */
public class StudentRedirectStrategy implements LoginRedirectStrategy {
	@Override
	public String getRedirectPath() {
		return "/dashboard";
	}
}
