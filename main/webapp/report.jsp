<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Отчёт</title>
	
	<link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/custom.css" rel="stylesheet">
</head>
<body>
<h2>Отчёт по единицам</h2>
<form action="report" method="post">
    <div class = "row">
    	<label>Период с:</label>
    	<input type="date" class = "datefield" name="startDate" required>
    </div>
    <div class = "row">	
    	<label>по:</label>
    	<input type="date" class = "datefield" name="endDate" required>
    </div>
    <button type="submit">Показать</button>
</form>
<br>
<% if(request.getAttribute("totalUnits") != null) { %>
    <p>Количество единиц за период 
    с <%= request.getAttribute("startDate") %> по <%= request.getAttribute("endDate") %>: 
    <b><%= request.getAttribute("totalUnits") %></b></p>
<% } %>
<br>
<a href="register.jsp">Сменить инструктора</a>
</body>
</html>