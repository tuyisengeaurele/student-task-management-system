package com.studenttask.servlet;

import java.io.IOException;

import com.studenttask.model.User;
import com.studenttask.service.AuthService;
import com.studenttask.util.ServiceResult;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/register")
public class RegisterServlet extends BaseServlet {
	private static final long serialVersionUID = 1L;

	private final AuthService authService = new AuthService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		forward(request, response, "/views/register.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String fullName = request.getParameter("fullName");
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		ServiceResult<User> result = authService.register(fullName, email, password, "STUDENT");

		if (result.isSuccess()) {
			redirect(request, response, "/login?success=registered");
			return;
		}

		request.setAttribute("errorMessage", result.getMessage());
		request.setAttribute("fullName", fullName);
		request.setAttribute("email", email);
		forward(request, response, "/views/register.jsp");
	}
}
