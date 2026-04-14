package com.studenttask.servlet;

import java.io.IOException;
import java.util.List;

import com.studenttask.model.Task;
import com.studenttask.service.TaskService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/dashboard")
public class DashboardServlet extends BaseServlet {
	private static final long serialVersionUID = 1L;

	private final TaskService taskService = new TaskService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Integer userId = getCurrentUserId(request);
		List<Task> tasks = taskService.getTasksByStudent(userId);
		request.setAttribute("tasks", tasks);
		forward(request, response, "/views/dashboard.jsp");
	}
}
