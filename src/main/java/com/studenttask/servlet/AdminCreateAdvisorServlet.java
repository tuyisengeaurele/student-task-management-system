package com.studenttask.servlet;

import java.io.IOException;

import com.studenttask.model.User;
import com.studenttask.service.AuthService;
import com.studenttask.util.ServiceResult;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/admin/create-advisor")
public class AdminCreateAdvisorServlet extends BaseServlet {
	private static final long serialVersionUID = 1L;

	private final AuthService authService = new AuthService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		forward(request, response, "/views/admin-create-advisor.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String fullName = request.getParameter("fullName");
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		ServiceResult<User> result = authService.register(fullName, email, password, "ADVISOR");

		if (result.isSuccess()) {
			redirect(request, response, "/admin/create-advisor?success=created");
			return;
		}

		request.setAttribute("errorMessage", result.getMessage());
		request.setAttribute("fullName", fullName);
		request.setAttribute("email", email);
		forward(request, response, "/views/admin-create-advisor.jsp");
	}
}
