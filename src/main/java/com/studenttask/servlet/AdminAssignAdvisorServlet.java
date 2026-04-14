package com.studenttask.servlet;

import java.io.IOException;
import java.util.List;

import com.studenttask.model.User;
import com.studenttask.service.AdvisorService;
import com.studenttask.util.ServiceResult;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/admin/assign-advisor")
public class AdminAssignAdvisorServlet extends BaseServlet {
	private static final long serialVersionUID = 1L;

	private final AdvisorService advisorService = new AdvisorService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setAttribute("advisors", advisorService.getAllAdvisors());
		request.setAttribute("students", advisorService.getAllStudents());
		forward(request, response, "/views/admin-assign-advisor.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			int advisorId = Integer.parseInt(request.getParameter("advisorId"));
			int studentId = Integer.parseInt(request.getParameter("studentId"));

			ServiceResult<Void> result = advisorService.assignStudentToAdvisor(advisorId, studentId);

			if (result.isSuccess()) {
				redirect(request, response, "/admin/assign-advisor?success=assigned");
				return;
			}

			List<User> advisors = advisorService.getAllAdvisors();
			List<User> students = advisorService.getAllStudents();
			request.setAttribute("errorMessage", result.getMessage());
			request.setAttribute("advisors", advisors);
			request.setAttribute("students", students);
			forward(request, response, "/views/admin-assign-advisor.jsp");

		} catch (NumberFormatException e) {
			redirect(request, response, "/admin/assign-advisor?error=invalidselection");
		}
	}
}
