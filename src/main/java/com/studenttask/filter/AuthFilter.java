package com.studenttask.filter;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;

/**
 * Filter that ensures only authenticated users can access protected URLs.
 * Unauthenticated requests are redirected to /login.
 */
@WebFilter(urlPatterns = { "/dashboard", "/create-task", "/edit-task", "/delete-task", "/complete-task", "/filter-task",
		"/advisor-summary", "/admin/*" })
public class AuthFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;

		HttpSession session = req.getSession(false);
		boolean loggedIn = session != null && session.getAttribute("userId") != null;

		if (!loggedIn) {
			resp.sendRedirect(req.getContextPath() + "/login");
			return;
		}
		chain.doFilter(request, response);
	}
}
