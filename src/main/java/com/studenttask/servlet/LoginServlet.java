package com.studenttask.servlet;

import java.io.IOException;

import com.studenttask.factory.RedirectStrategyFactory;
import com.studenttask.model.User;
import com.studenttask.service.AuthService;
import com.studenttask.strategy.LoginRedirectStrategy;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends BaseServlet {
	private static final long serialVersionUID = 1L;

	private final AuthService authService = new AuthService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		forward(request, response, "/views/login.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		User user = authService.login(email, password);

		if (user != null) {
			HttpSession session = request.getSession();
			session.setAttribute("userId", user.getUserId());
			session.setAttribute("fullName", user.getFullName());
			session.setAttribute("role", user.getRole());

			LoginRedirectStrategy strategy = RedirectStrategyFactory.getStrategy(user.getRole());
			redirect(request, response, strategy.getRedirectPath());
			return;
		}

		request.setAttribute("errorMessage", "Invalid email or password.");
		request.setAttribute("email", email);
		forward(request, response, "/views/login.jsp");
	}
}
