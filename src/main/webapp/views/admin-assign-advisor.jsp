<%@ page import="java.util.List"%>
<%@ page import="com.studenttask.model.User"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Assign Students - Admin</title>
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
	margin: 60px auto;
	background: white;
	padding: 35px;
	border-radius: 10px;
	box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
}

h2 {
	text-align: center;
	color: #0f3460;
	margin-bottom: 6px;
}

.subtitle {
	text-align: center;
	color: #888;
	font-size: 0.85rem;
	margin-bottom: 24px;
}

label {
	display: block;
	margin-bottom: 4px;
	color: #555;
	font-weight: bold;
	font-size: 0.9rem;
}

select {
	width: 100%;
	padding: 10px 12px;
	margin-bottom: 18px;
	border: 1px solid #ccc;
	border-radius: 6px;
	font-size: 1rem;
}

select:focus {
	outline: none;
	border-color: #0f3460;
}

.btn {
	display: inline-block;
	padding: 10px 16px;
	border: none;
	text-decoration: none;
	color: white;
	border-radius: 6px;
	cursor: pointer;
	font-size: 0.9rem;
	font-weight: bold;
	margin-top: 4px;
}

.btn-primary {
	background: #0f3460;
}

.btn-secondary {
	background: #6c757d;
	margin-left: 8px;
}

.btn-danger {
	background: #dc3545;
	margin-left: 8px;
}

.alert {
	padding: 10px 14px;
	border-radius: 6px;
	margin-bottom: 16px;
	font-size: 0.9rem;
	text-align: center;
}

.alert-error {
	background: #f8d7da;
	color: #721c24;
}

.alert-success {
	background: #d4edda;
	color: #155724;
}

.footer-info {
	text-align: center;
	margin-top: 20px;
	font-size: 0.85rem;
	color: #888;
}
</style>
</head>
<body>
	<div class="container">
		<h2>Assign Student to Advisor</h2>
		<div class="subtitle">Admin Panel</div>

		<%
        String errorMessage = (String) request.getAttribute("errorMessage");
        String success      = request.getParameter("success");
    %>
		<% if (errorMessage != null) { %><div class="alert alert-error"><%= errorMessage %></div>
		<% } %>
		<% if ("assigned".equals(success)) { %><div class="alert alert-success">Student
			assigned to advisor successfully.</div>
		<% } %>

		<form action="<%= request.getContextPath() %>/admin/assign-advisor"
			method="post">
			<label>Select Advisor</label> <select name="advisorId" required>
				<option value="">-- Choose Advisor --</option>
				<%
                List<User> advisors = (List<User>) request.getAttribute("advisors");
                if (advisors != null) {
                    for (User advisor : advisors) {
            %>
				<option value="<%= advisor.getUserId() %>">
					<%= advisor.getFullName() %> -
					<%= advisor.getUniversityEmail() %>
				</option>
				<%  } } %>
			</select> <label>Select Student</label> <select name="studentId" required>
				<option value="">-- Choose Student --</option>
				<%
                List<User> students = (List<User>) request.getAttribute("students");
                if (students != null) {
                    for (User student : students) {
            %>
				<option value="<%= student.getUserId() %>">
					<%= student.getFullName() %> -
					<%= student.getUniversityEmail() %>
				</option>
				<%  } } %>
			</select>

			<button class="btn btn-primary" type="submit">Assign</button>
			<a class="btn btn-secondary"
				href="<%= request.getContextPath() %>/admin/create-advisor">Create
				Advisor</a> <a class="btn btn-danger"
				href="<%= request.getContextPath() %>/logout">Logout</a>
		</form>

		<div class="footer-info">
			Logged in as: <strong><%= session.getAttribute("fullName") %></strong>
		</div>
	</div>
</body>
</html>
