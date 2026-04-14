<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Task Management System</title>
<style>
* {
	box-sizing: border-box;
}

body {
	font-family: Arial, sans-serif;
	background: linear-gradient(135deg, #1a1a2e 0%, #16213e 50%, #0f3460 100%);
	min-height: 100vh;
	display: flex;
	align-items: center;
	justify-content: center;
	margin: 0;
}

.card {
	background: white;
	padding: 50px 40px;
	border-radius: 12px;
	box-shadow: 0 8px 32px rgba(0, 0, 0, 0.3);
	text-align: center;
	max-width: 420px;
	width: 100%;
}

h1 {
	color: #0f3460;
	font-size: 1.6rem;
	margin-bottom: 8px;
}

p {
	color: #666;
	margin-bottom: 30px;
}

.btn {
	display: inline-block;
	margin: 8px;
	padding: 12px 28px;
	text-decoration: none;
	color: white;
	border-radius: 6px;
	font-size: 1rem;
	font-weight: bold;
	transition: opacity 0.2s;
}

.btn:hover {
	opacity: 0.85;
}

.btn-register {
	background: #0f3460;
}

.btn-login {
	background: #28a745;
}
</style>
</head>
<body>
	<div class="card">
		<h1>Student Task Management System</h1>
		<p>Organize and track your academic tasks in one place.</p>
		<a class="btn btn-register"
			href="<%= request.getContextPath() %>/register">Register</a> <a
			class="btn btn-login" href="<%= request.getContextPath() %>/login">Login</a>
	</div>
</body>
</html>
