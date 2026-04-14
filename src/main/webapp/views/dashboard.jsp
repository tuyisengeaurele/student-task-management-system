<%@ page import="java.util.List"%>
<%@ page import="com.studenttask.model.Task"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard - Student Task Management System</title>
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
	border: none;
	cursor: pointer;
	margin-left: 6px;
}

.btn-create {
	background: #28a745;
}

.btn-logout {
	background: #dc3545;
}

.btn-filter {
	background: #17a2b8;
}

.btn-reset {
	background: #6c757d;
}

.btn-edit {
	background: #ffc107;
	color: #333;
}

.btn-delete {
	background: #dc3545;
}

.btn-complete {
	background: #28a745;
}

.filter-bar {
	background: white;
	padding: 16px 20px;
	border-radius: 8px;
	border: 1px solid #ddd;
	margin-bottom: 20px;
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	gap: 10px;
}

.filter-bar label {
	font-weight: bold;
	color: #555;
	margin-right: 4px;
}

select {
	padding: 8px 10px;
	border: 1px solid #ccc;
	border-radius: 5px;
	font-size: 0.9rem;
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
	vertical-align: middle;
}

tr:last-child td {
	border-bottom: none;
}

tr:hover td {
	background: #f8f9fa;
}

.badge {
	display: inline-block;
	padding: 3px 10px;
	border-radius: 12px;
	font-size: 0.78rem;
	font-weight: bold;
}

.badge-pending {
	background: #fff3cd;
	color: #856404;
}

.badge-completed {
	background: #d4edda;
	color: #155724;
}

.badge-low {
	background: #d1ecf1;
	color: #0c5460;
}

.badge-medium {
	background: #fff3cd;
	color: #856404;
}

.badge-high {
	background: #f8d7da;
	color: #721c24;
}

.alert {
	padding: 10px 16px;
	border-radius: 6px;
	margin-bottom: 16px;
	font-size: 0.9rem;
}

.alert-success {
	background: #d4edda;
	color: #155724;
}

.alert-error {
	background: #f8d7da;
	color: #721c24;
}

.empty-state {
	text-align: center;
	padding: 40px;
	background: white;
	border-radius: 8px;
	color: #888;
}

.action-form {
	display: inline;
}
</style>
</head>
<body>

	<div class="top-bar">
		<h2>
			Welcome,
			<%= session.getAttribute("fullName") %></h2>
		<div>
			<a class="btn btn-create"
				href="<%= request.getContextPath() %>/create-task">+ New Task</a> <a
				class="btn btn-logout" href="<%= request.getContextPath() %>/logout">Logout</a>
		</div>
	</div>

	<%
    String success = request.getParameter("success");
    String error   = request.getParameter("error");
%>
	<% if ("created".equals(success))   { %><div class="alert alert-success">Task
		created successfully.</div>
	<% } %>
	<% if ("updated".equals(success))   { %><div class="alert alert-success">Task
		updated successfully.</div>
	<% } %>
	<% if ("deleted".equals(success))   { %><div class="alert alert-success">Task
		deleted successfully.</div>
	<% } %>
	<% if ("completed".equals(success)) { %><div class="alert alert-success">Task
		marked as completed.</div>
	<% } %>
	<% if (error != null)               { %><div class="alert alert-error">An
		error occurred. Please try again.</div>
	<% } %>

	<form class="filter-bar"
		action="<%= request.getContextPath() %>/filter-task" method="get">
		<label>Status:</label> <select name="status">
			<option value="">All Statuses</option>
			<option value="PENDING"
				<%= "PENDING".equals(request.getAttribute("selectedStatus"))   ? "selected" : "" %>>Pending</option>
			<option value="COMPLETED"
				<%= "COMPLETED".equals(request.getAttribute("selectedStatus")) ? "selected" : "" %>>Completed</option>
		</select> <label>Priority:</label> <select name="priority">
			<option value="">All Priorities</option>
			<option value="LOW"
				<%= "LOW".equals(request.getAttribute("selectedPriority"))    ? "selected" : "" %>>Low</option>
			<option value="MEDIUM"
				<%= "MEDIUM".equals(request.getAttribute("selectedPriority")) ? "selected" : "" %>>Medium</option>
			<option value="HIGH"
				<%= "HIGH".equals(request.getAttribute("selectedPriority"))   ? "selected" : "" %>>High</option>
		</select>
		<button class="btn btn-filter" type="submit">Filter</button>
		<a class="btn btn-reset"
			href="<%= request.getContextPath() %>/dashboard">Reset</a>
	</form>

	<%
    List<Task> tasks = (List<Task>) request.getAttribute("tasks");
    if (tasks != null && !tasks.isEmpty()) {
%>
	<table>
		<thead>
			<tr>
				<th>Title</th>
				<th>Description</th>
				<th>Due Date</th>
				<th>Priority</th>
				<th>Status</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<% for (Task task : tasks) {
           String priorityLower = task.getPriority() != null ? task.getPriority().toLowerCase() : "medium";
           String statusLower   = task.getStatus()   != null ? task.getStatus().toLowerCase()   : "pending";
    %>
			<tr>
				<td><strong><%= task.getTitle() %></strong></td>
				<td><%= task.getDescription() != null ? task.getDescription() : "" %></td>
				<td><%= task.getDueDate() != null ? task.getDueDate().toString().substring(0, 16).replace("T", " ") : "" %></td>
				<td><span class="badge badge-<%= priorityLower %>"><%= task.getPriority() %></span></td>
				<td><span class="badge badge-<%= statusLower %>"><%= task.getStatus() %></span></td>
				<td><a class="btn btn-edit"
					href="<%= request.getContextPath() %>/edit-task?taskId=<%= task.getTaskId() %>">Edit</a>

					<form class="action-form"
						action="<%= request.getContextPath() %>/delete-task" method="post"
						onsubmit="return confirm('Delete this task?');">
						<input type="hidden" name="taskId" value="<%= task.getTaskId() %>">
						<button class="btn btn-delete" type="submit">Delete</button>
					</form> <% if (!"COMPLETED".equalsIgnoreCase(task.getStatus())) { %>
					<form class="action-form"
						action="<%= request.getContextPath() %>/complete-task"
						method="post">
						<input type="hidden" name="taskId" value="<%= task.getTaskId() %>">
						<button class="btn btn-complete" type="submit">Complete</button>
					</form> <% } %></td>
			</tr>
			<% } %>
		</tbody>
	</table>
	<% } else { %>
	<div class="empty-state">
		<p>
			No tasks found. <a href="<%= request.getContextPath() %>/create-task">Create
				your first task</a>.
		</p>
	</div>
	<% } %>

</body>
</html>
