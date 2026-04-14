package com.studenttask.servlet;

import java.io.IOException;
import java.util.List;

import com.studenttask.model.TaskSummary;
import com.studenttask.service.AdvisorService;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

/**
 * Async servlet that loads advisor student summaries without blocking the
 * request thread.
 */
@WebServlet(value = "/advisor-summary", asyncSupported = true)
public class AdvisorSummaryServlet extends BaseServlet {
	private static final long serialVersionUID = 1L;

	private final AdvisorService advisorService = new AdvisorService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		final AsyncContext asyncContext = request.startAsync();
		asyncContext.setTimeout(10000);

		asyncContext.start(() -> {
			try {
				HttpServletRequest asyncReq = (HttpServletRequest) asyncContext.getRequest();
				Integer advisorId = getCurrentUserId(asyncReq);

				List<TaskSummary> summaries = advisorService.getAssignedStudentSummaries(advisorId);
				asyncReq.setAttribute("summaries", summaries);
				asyncContext.dispatch("/views/advisor-summary.jsp");

			} catch (Exception e) {
				try {
					HttpServletResponse asyncResp = (HttpServletResponse) asyncContext.getResponse();
					HttpServletRequest asyncReq = (HttpServletRequest) asyncContext.getRequest();
					asyncResp.sendRedirect(asyncReq.getContextPath() + "/login?error=summary");
				} catch (IOException ignored) {
				}
			}
		});
	}
}
