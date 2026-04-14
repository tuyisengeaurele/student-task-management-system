<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register - Student Task Management System</title>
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
	width: 420px;
	margin: 70px auto;
	background: #fff;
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

input[type=text], input[type=email], input[type=password] {
	width: 100%;
	padding: 10px 12px;
	margin-bottom: 18px;
	border: 1px solid #ccc;
	border-radius: 6px;
	font-size: 1rem;
}

input:focus {
	outline: none;
	border-color: #0f3460;
}

button {
	width: 100%;
	padding: 11px;
	background: #0f3460;
	border: none;
	color: white;
	font-size: 1rem;
	border-radius: 6px;
	cursor: pointer;
	font-weight: bold;
}

button:hover {
	background: #0c2a4f;
}

.alert-error {
	background: #f8d7da;
	color: #721c24;
	padding: 10px 14px;
	border-radius: 6px;
	margin-bottom: 16px;
	text-align: center;
	font-size: 0.9rem;
}

.link {
	text-align: center;
	margin-top: 18px;
	font-size: 0.9rem;
}

.link a {
	color: #0f3460;
	text-decoration: none;
	font-weight: bold;
}
</style>
</head>
<body>
	<div class="container">
		<h2>Student Registration</h2>

		<%
        String errorMessage = (String) request.getAttribute("errorMessage");
    %>
		<% if (errorMessage != null) { %>
		<div class="alert-error"><%= errorMessage %></div>
		<% } %>

		<form action="<%= request.getContextPath() %>/register" method="post">
			<label>Full Name</label> <input type="text" name="fullName"
				value="<%= request.getAttribute("fullName") != null ? request.getAttribute("fullName") : "" %>"
				required placeholder="Jane Doe"> <label>University
				Email</label> <input type="email" name="email"
				value="<%= request.getAttribute("email") != null ? request.getAttribute("email") : "" %>"
				required placeholder="jane@university.ca"> <label>Password</label>
			<input type="password" name="password" required
				placeholder="••••••••">

			<button type="submit">Create Account</button>
		</form>

		<div class="link">
			Already have an account? <a
				href="<%= request.getContextPath() %>/login">Login here</a>
		</div>
	</div>
</body>
</html>
