<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/index.css"/>
</head>
<body>
<%@ include file="menu.jsp" %>
	<div class="container"><h1>Hey i am servicing page</h1></div>
		<script src="<%=application.getContextPath()%>/javascript/index.js"></script>
</body>
</html>