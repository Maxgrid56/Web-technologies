<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Отчёт ЛФК+</title>
	
	<!-- Ссылки на библиотеку стилей и кастомного стиля -->
	<link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/custom.css" rel="stylesheet">
</head>
<body>
<h2>Отчёт ЛФК+</h2>
<% if(request.getParameter("error") != null) { %>
    <p style="color:red">Введите ФИО</p>
<% } %>
<form action="register" method="post">
    <div class = "row">
    	<label>ФИО:</label>
    	<input type="text" class = "textfield" name="fio" required>
    </div>
    <div class = "row">
    <button type="submit" name="action" value="units">Ввод единиц</button>
    <button type="submit" name="action" value="report">Показать отчёт</button>
    </div>
</form>
<br>
<a href="delete.jsp">Удалить ранее введённого инструктора</a>
</body>
</html>