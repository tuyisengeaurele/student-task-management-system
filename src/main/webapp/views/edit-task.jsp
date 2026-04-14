<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.studenttask.model.Task" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Task - Student Task Management System</title>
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

.btn-back:hover {
    background: #5a6268;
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
        <h2>Edit Task</h2>

        <%
            Task task = (Task) request.getAttribute("task");
            String errorMessage = (String) request.getAttribute("errorMessage");
        %>

        <% if (errorMessage != null) { %>
        <div class="alert-error"><%= errorMessage %></div>
        <% } %>

        <% if (task != null) { %>
        <form action="<%= request.getContextPath() %>/edit-task" method="post">
            <input type="hidden" name="taskId" value="<%= task.getTaskId() %>">

            <label>Title *</label>
            <input type="text" name="title" value="<%= task.getTitle() %>" required
                   placeholder="Assignment 1 - Data Structures">

            <label>Description</label>
            <textarea name="description" placeholder="Optional details..."><%= task.getDescription() != null ? task.getDescription() : "" %></textarea>

            <label>Due Date &amp; Time *</label>
            <input type="datetime-local" name="dueDate"
                   value="<%= task.getDueDate() != null ? task.getDueDate().toString().replace(" ", "T") : "" %>"
                   required>

            <label>Priority *</label>
            <select name="priority" required>
                <option value="">Select Priority</option>
                <option value="LOW"    <%= "LOW".equals(task.getPriority())    ? "selected" : "" %>>Low</option>
                <option value="MEDIUM" <%= "MEDIUM".equals(task.getPriority()) ? "selected" : "" %>>Medium</option>
                <option value="HIGH"   <%= "HIGH".equals(task.getPriority())   ? "selected" : "" %>>High</option>
            </select>

            <button class="btn btn-save" type="submit">Update Task</button>
            <a class="btn btn-back" href="<%= request.getContextPath() %>/dashboard">Cancel</a>
        </form>
        <% } else { %>
        <p style="text-align:center;color:#721c24;">Task not found or access denied.</p>
        <a class="btn btn-back" href="<%= request.getContextPath() %>/dashboard">Back to Dashboard</a>
        <% } %>
    </div>
</body>
</html>
