package com.studenttask.servlet;

import java.io.IOException;
import java.util.List;

import com.studenttask.model.Task;
import com.studenttask.service.TaskService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/filter-task")
public class FilterTaskServlet extends BaseServlet {
	private static final long serialVersionUID = 1L;

	private final TaskService taskService = new TaskService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Integer userId = getCurrentUserId(request);
		String status = request.getParameter("status");
		String priority = request.getParameter("priority");

		List<Task> tasks = taskService.getTasksByFilter(userId, status, priority);
		request.setAttribute("tasks", tasks);
		request.setAttribute("selectedStatus", status);
		request.setAttribute("selectedPriority", priority);
		forward(request, response, "/views/dashboard.jsp");
	}
}
