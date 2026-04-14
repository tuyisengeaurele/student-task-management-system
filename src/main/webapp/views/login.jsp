<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login - Student Task Management System</title>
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
	width: 400px;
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

input[type=email], input[type=password] {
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
	background: #28a745;
	border: none;
	color: white;
	font-size: 1rem;
	border-radius: 6px;
	cursor: pointer;
	font-weight: bold;
}

button:hover {
	background: #218838;
}

.alert {
	padding: 10px 14px;
	border-radius: 6px;
	margin-bottom: 16px;
	text-align: center;
	font-size: 0.9rem;
}

.alert-error {
	background: #f8d7da;
	color: #721c24;
}

.alert-success {
	background: #d4edda;
	color: #155724;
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
		<h2>Login</h2>

		<%
		String errorMessage = (String) request.getAttribute("errorMessage");
		String success = request.getParameter("success");
		%>

		<%
		if (errorMessage != null) {
		%>
		<div class="alert alert-error"><%=errorMessage%></div>
		<%
		}
		%>
		<%
		if ("registered".equals(success)) {
		%>
		<div class="alert alert-success">Registration successful. Please
			log in.</div>
		<%
		}
		%>
		<%
		if ("loggedout".equals(success)) {
		%>
		<div class="alert alert-success">You have been logged out.</div>
		<%
		}
		%>

		<form action="<%=request.getContextPath()%>/login" method="post">
			<label>Email</label> <input type="email" name="email"
				value="<%=request.getAttribute("email") != null ? request.getAttribute("email") : ""%>"
				required placeholder="your@email.com"> <label>Password</label>
			<input type="password" name="password" required
				placeholder="••••••••">

			<button type="submit">Login</button>
		</form>

		<div class="link">
			Don't have an account? <a
				href="<%=request.getContextPath()%>/register">Register here</a>
		</div>
	</div>
</body>
</html>
