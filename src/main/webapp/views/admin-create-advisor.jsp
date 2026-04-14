<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Create Advisor - Admin</title>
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
	width: 460px;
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

.btn-primary:hover {
	background: #0c2a4f;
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
		<h2>Create Advisor Account</h2>
		<div class="subtitle">Admin Panel</div>

		<%
		String errorMessage = (String) request.getAttribute("errorMessage");
		String success = request.getParameter("success");
		%>
		<%
		if (errorMessage != null) {
		%><div class="alert alert-error"><%=errorMessage%></div>
		<%
		}
		%>
		<%
		if ("created".equals(success)) {
		%><div class="alert alert-success">Advisor
			account created successfully.</div>
		<%
		}
		%>

		<form action="<%=request.getContextPath()%>/admin/create-advisor"
			method="post">
			<label>Full Name</label> <input type="text" name="fullName"
				value="<%=request.getAttribute("fullName") != null ? request.getAttribute("fullName") : ""%>"
				required placeholder="Dr. Jane Smith"> <label>Email</label>
			<input type="email" name="email"
				value="<%=request.getAttribute("email") != null ? request.getAttribute("email") : ""%>"
				required placeholder="advisor@university.ca"> <label>Password</label>
			<input type="password" name="password" required
				placeholder="••••••••">

			<button class="btn btn-primary" type="submit">Create Advisor</button>
			<a class="btn btn-secondary"
				href="<%=request.getContextPath()%>/admin/assign-advisor">Assign
				Students</a> <a class="btn btn-danger"
				href="<%=request.getContextPath()%>/logout">Logout</a>
		</form>

		<div class="footer-info">
			Logged in as: <strong><%=session.getAttribute("fullName")%></strong>
		</div>
	</div>
</body>
</html>
