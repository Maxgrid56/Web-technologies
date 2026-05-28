<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Ввод единиц</title>
	
	<link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/custom.css" rel="stylesheet">
</head>
<body>
<h2>Ввод единиц</h2>
<form action="units" method="post">
    <div class = "row">	
    	<label>Количество единиц (только число):</label>
    	<input type="number" class = "textfield" step="1" name="units" required>
    </div>
    <button type="submit">Ввести</button>
</form>
<% if(request.getAttribute("message") != null) { %>
    <p style="color:green"><%= request.getAttribute("message") %></p>
<% } %>
<% if(request.getAttribute("error") != null) { %>
    <p style="color:red"><%= request.getAttribute("error") %></p>
<% } %>
<br>
<a href="register.jsp">Сменить инструктора</a>
</body>
</html>