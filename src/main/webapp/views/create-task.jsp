<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Create Task - Student Task Management System</title>
<style>
* {
	box-sizing: border-box;
}

body {
	font-family: Arial, sans-serif;
	background: #f0f2f5;
	margin: 0;
	padding: 0;
}

.container {
	width: 520px;
	margin: 50px auto;
	background: white;
	padding: 35px;
	border-radius: 10px;
	box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
}

h2 {
	text-align: center;
	color: #0f3460;
	margin-bottom: 24px;
}

label {
	display: block;
	margin-bottom: 4px;
	color: #555;
	font-weight: bold;
	font-size: 0.9rem;
}

input[type=text], input[type=datetime-local], textarea, select {
	width: 100%;
	padding: 10px 12px;
	margin-bottom: 18px;
	border: 1px solid #ccc;
	border-radius: 6px;
	font-size: 1rem;
}

textarea {
	resize: vertical;
	height: 100px;
}

input:focus, textarea:focus, select:focus {
	outline: none;
	border-color: #0f3460;
}

.btn {
	display: inline-block;
	padding: 10px 20px;
	border: none;
	text-decoration: none;
	color: white;
	border-radius: 6px;
	cursor: pointer;
	font-size: 1rem;
	font-weight: bold;
}

.btn-save {
	background: #0f3460;
}

.btn-save:hover {
	background: #0c2a4f;
}

.btn-back {
	background: #6c757d;
	margin-left: 10px;
}

.alert-error {
	background: #f8d7da;
	color: #721c24;
	padding: 10px 14px;
	border-radius: 6px;
	margin-bottom: 18px;
	text-align: center;
	font-size: 0.9rem;
}
</style>
</head>
<body>
	<div class="container">
		<h2>Create New Task</h2>

		<%
        String errorMessage = (String) request.getAttribute("errorMessage");
    %>
		<% if (errorMessage != null) { %>
		<div class="alert-error"><%= errorMessage %></div>
		<% } %>

		<form action="<%= request.getContextPath() %>/create-task"
			method="post">
			<label>Title *</label> <input type="text" name="title"
				value="<%= request.getAttribute("title") != null ? request.getAttribute("title") : "" %>"
				required placeholder="Assignment 1 - Data Structures"> <label>Description</label>
			<textarea name="description" placeholder="Optional details..."><%= request.getAttribute("description") != null ? request.getAttribute("description") : "" %></textarea>

			<label>Due Date &amp; Time *</label> <input type="datetime-local"
				name="dueDate"
				value="<%= request.getAttribute("dueDate") != null ? request.getAttribute("dueDate") : "" %>"
				required> <label>Priority *</label> <select name="priority"
				required>
				<option value="">Select Priority</option>
				<option value="LOW"
					<%= "LOW".equals(request.getAttribute("priority"))    ? "selected" : "" %>>Low</option>
				<option value="MEDIUM"
					<%= "MEDIUM".equals(request.getAttribute("priority")) ? "selected" : "" %>>Medium</option>
				<option value="HIGH"
					<%= "HIGH".equals(request.getAttribute("priority"))   ? "selected" : "" %>>High</option>
			</select>

			<button class="btn btn-save" type="submit">Save Task</button>
			<a class="btn btn-back"
				href="<%= request.getContextPath() %>/dashboard">Back</a>
		</form>
	</div>
</body>
</html>
