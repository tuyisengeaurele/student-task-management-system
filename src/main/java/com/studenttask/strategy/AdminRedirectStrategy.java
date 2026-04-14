package com.studenttask.strategy;

/** Redirects authenticated admins to the advisor management page. */
public class AdminRedirectStrategy implements LoginRedirectStrategy {
	@Override
	public String getRedirectPath() {
		return "/admin/create-advisor";
	}
}
