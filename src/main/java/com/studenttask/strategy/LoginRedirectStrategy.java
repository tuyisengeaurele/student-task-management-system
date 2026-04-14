package com.studenttask.strategy;

/**
 * Strategy interface for role-based post-login redirection. Each role has its
 * own implementation.
 */
public interface LoginRedirectStrategy {
	String getRedirectPath();
}
