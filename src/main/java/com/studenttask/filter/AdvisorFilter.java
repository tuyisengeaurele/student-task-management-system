package com.studenttask.filter;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;

/**
 * Filter that restricts /advisor-summary to ADVISOR-role users only.
 */
@WebFilter("/advisor-summary")
public class AdvisorFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;
		HttpSession sess = req.getSession(false);

		if (sess == null || sess.getAttribute("userId") == null) {
			resp.sendRedirect(req.getContextPath() + "/login");
			return;
		}

		String role = (String) sess.getAttribute("role");
		if (!"ADVISOR".equalsIgnoreCase(role)) {
			resp.sendRedirect(req.getContextPath() + "/dashboard");
			return;
		}
		chain.doFilter(request, response);
	}
}
