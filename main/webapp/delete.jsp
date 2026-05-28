<%@ page import="dao.InstructorDAO, java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    InstructorDAO dao = new InstructorDAO();
    List<String> instructors = dao.getAllInstructors();
%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Удаление инструктора</title>
	
	<link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/custom.css" rel="stylesheet">
</head>
<body>
<h2>Удаление инструктора</h2>
<form action="delete" method="post">
    <div class = "row">
    	<select name="fio" class = "textfield" required>
        	<option value="">Выберите инструктора</option>
        	<% for(String inst : instructors) { %>
            	<option value="<%= inst %>"><%= inst %></option>
        	<% } %>
    	</select>
    	<button type="submit">Удалить</button>
	</div>
</form>
<br>
<a href="register.jsp">Назад к регистрации</a>
</body>
</html>