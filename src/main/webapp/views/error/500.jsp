<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>500 - Internal Server Error</title>
<style>
* { box-sizing: border-box; margin: 0; padding: 0; }
body {
    font-family: Arial, sans-serif;
    background: #f0f2f5;
    display: flex;
    align-items: center;
    justify-content: center;
    min-height: 100vh;
}
.error-box {
    background: white;
    padding: 50px 60px;
    border-radius: 12px;
    box-shadow: 0 4px 20px rgba(0,0,0,0.1);
    text-align: center;
    max-width: 480px;
}
.code  { font-size: 6rem; font-weight: bold; color: #c0392b; line-height: 1; }
.title { font-size: 1.5rem; color: #333; margin: 16px 0 10px; }
.msg   { color: #666; font-size: 0.95rem; margin-bottom: 30px; }
.btn {
    display: inline-block;
    padding: 12px 28px;
    background: #0f3460;
    color: white;
    border-radius: 6px;
    text-decoration: none;
    font-weight: bold;
    font-size: 0.95rem;
}
.btn:hover { background: #0c2a4f; }
</style>
</head>
<body>
    <div class="error-box">
        <div class="code">500</div>
        <div class="title">Internal Server Error</div>
        <p class="msg">Something went wrong on our end. Please try again later or contact support.</p>
        <a class="btn" href="<%= request.getContextPath() %>/dashboard">Return Home</a>
    </div>
</body>
</html>
