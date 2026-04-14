package com.studenttask.servlet;

import java.io.IOException;

import com.studenttask.model.Task;
import com.studenttask.service.TaskService;
import com.studenttask.util.ServiceResult;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/create-task")
public class CreateTaskServlet extends BaseServlet {
	private static final long serialVersionUID = 1L;

	private final TaskService taskService = new TaskService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		forward(request, response, "/views/create-task.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Integer userId = getCurrentUserId(request);
		String title = request.getParameter("title");
		String description = request.getParameter("description");
		String dueDate = request.getParameter("dueDate");
		String priority = request.getParameter("priority");

		ServiceResult<Task> result = taskService.createTask(userId, title, description, dueDate, priority);

		if (result.isSuccess()) {
			redirect(request, response, "/dashboard?success=created");
			return;
		}

		request.setAttribute("errorMessage", result.getMessage());
		request.setAttribute("title", title);
		request.setAttribute("description", description);
		request.setAttribute("dueDate", dueDate);
		request.setAttribute("priority", priority);
		forward(request, response, "/views/create-task.jsp");
	}
}
