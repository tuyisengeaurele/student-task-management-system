package com.studenttask.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.*;

/**
 * Abstract base servlet providing shared session and navigation helpers. All
 * application servlets extend this class.
 */
public abstract class BaseServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected Integer getCurrentUserId(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		return session == null ? null : (Integer) session.getAttribute("userId");
	}

	protected String getCurrentUserRole(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		return session == null ? null : (String) session.getAttribute("role");
	}

	protected void redirect(HttpServletRequest request, HttpServletResponse response, String path) throws IOException {
		response.sendRedirect(request.getContextPath() + path);
	}

	protected void forward(HttpServletRequest request, HttpServletResponse response, String jspPath)
			throws ServletException, IOException {
		request.getRequestDispatcher(jspPath).forward(request, response);
	}
}
