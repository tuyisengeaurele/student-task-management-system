package com.studenttask.servlet;

import java.io.IOException;

import com.studenttask.service.TaskService;
import com.studenttask.util.ServiceResult;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/complete-task")
public class CompleteTaskServlet extends BaseServlet {
	private static final long serialVersionUID = 1L;

	private final TaskService taskService = new TaskService();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Integer userId = getCurrentUserId(request);

		try {
			int taskId = Integer.parseInt(request.getParameter("taskId"));
			ServiceResult<Void> result = taskService.markTaskCompleted(taskId, userId);

			redirect(request, response,
					result.isSuccess() ? "/dashboard?success=completed" : "/dashboard?error=completefailed");

		} catch (NumberFormatException e) {
			redirect(request, response, "/dashboard?error=invalidtask");
		}
	}
}
