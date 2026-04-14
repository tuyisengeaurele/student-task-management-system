<%@ page import="java.util.List"%>
<%@ page import="com.studenttask.model.TaskSummary"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Advisor Summary - Student Task Management System</title>
<style>
* {
	box-sizing: border-box;
}

body {
	font-family: Arial, sans-serif;
	background: #f0f2f5;
	margin: 0;
	padding: 20px;
}

.top-bar {
	display: flex;
	justify-content: space-between;
	align-items: center;
	background: #0f3460;
	color: white;
	padding: 14px 20px;
	border-radius: 8px;
	margin-bottom: 20px;
}

.top-bar h2 {
	margin: 0;
	font-size: 1.2rem;
}

.btn {
	display: inline-block;
	padding: 8px 16px;
	border-radius: 5px;
	text-decoration: none;
	color: white;
	font-size: 0.88rem;
	font-weight: bold;
	margin-left: 6px;
}

.btn-logout {
	background: #dc3545;
}

table {
	width: 100%;
	border-collapse: collapse;
	background: white;
	border-radius: 8px;
	overflow: hidden;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

th {
	background: #0f3460;
	color: white;
	padding: 13px 14px;
	text-align: left;
	font-size: 0.9rem;
}

td {
	padding: 12px 14px;
	border-bottom: 1px solid #eee;
	font-size: 0.9rem;
}

tr:last-child td {
	border-bottom: none;
}

tr:hover td {
	background: #f8f9fa;
}

.num {
	font-weight: bold;
	text-align: center;
}

.num-overdue {
	color: #dc3545;
}

.empty-state {
	background: white;
	padding: 40px;
	text-align: center;
	border-radius: 8px;
	color: #888;
}
</style>
</head>
<body>

	<div class="top-bar">
		<h2>
			Advisor Dashboard — Welcome,
			<%=session.getAttribute("fullName")%></h2>
		<div>
			<a class="btn btn-logout"
				href="<%=request.getContextPath()%>/logout">Logout</a>
		</div>
	</div>

	<%
	List<TaskSummary> summaries = (List<TaskSummary>) request.getAttribute("summaries");
	if (summaries != null && !summaries.isEmpty()) {
	%>
	<table>
		<thead>
			<tr>
				<th>Student Name</th>
				<th>Email</th>
				<th style="text-align: center;">Total</th>
				<th style="text-align: center;">Completed</th>
				<th style="text-align: center;">Pending</th>
				<th style="text-align: center;">Overdue</th>
			</tr>
		</thead>
		<tbody>
			<%
			for (TaskSummary s : summaries) {
			%>
			<tr>
				<td><strong><%=s.getFullName()%></strong></td>
				<td><%=s.getUniversityEmail()%></td>
				<td class="num"><%=s.getTotalTasks()%></td>
				<td class="num" style="color: #28a745;"><%=s.getCompletedTasks()%></td>
				<td class="num" style="color: #ffc107;"><%=s.getPendingTasks()%></td>
				<td class="num num-overdue"><%=s.getOverdueTasks()%></td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
	<%
	} else {
	%>
	<div class="empty-state">No students have been assigned to you
		yet.</div>
	<%
	}
	%>

</body>
</html>
