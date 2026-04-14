package com.studenttask.servlet;

import java.io.IOException;

import com.studenttask.model.Task;
import com.studenttask.service.TaskService;
import com.studenttask.util.ServiceResult;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/edit-task")
public class EditTaskServlet extends BaseServlet {
	private static final long serialVersionUID = 1L;

	private final TaskService taskService = new TaskService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Integer userId = getCurrentUserId(request);
		String taskIdStr = request.getParameter("taskId");

		try {
			int taskId = Integer.parseInt(taskIdStr);
			Task task = taskService.getTaskById(taskId, userId);

			if (task == null) {
				redirect(request, response, "/dashboard");
				return;
			}

			request.setAttribute("task", task);
			forward(request, response, "/views/edit-task.jsp");

		} catch (NumberFormatException e) {
			redirect(request, response, "/dashboard");
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Integer userId = getCurrentUserId(request);

		try {
			int taskId = Integer.parseInt(request.getParameter("taskId"));
			String title = request.getParameter("title");
			String description = request.getParameter("description");
			String dueDate = request.getParameter("dueDate");
			String priority = request.getParameter("priority");

			ServiceResult<Task> result = taskService.updateTask(taskId, userId, title, description, dueDate, priority);

			if (result.isSuccess()) {
				redirect(request, response, "/dashboard?success=updated");
				return;
			}

			Task task = taskService.getTaskById(taskId, userId);
			request.setAttribute("errorMessage", result.getMessage());
			request.setAttribute("task", task);
			forward(request, response, "/views/edit-task.jsp");

		} catch (NumberFormatException e) {
			redirect(request, response, "/dashboard");
		}
	}
}
