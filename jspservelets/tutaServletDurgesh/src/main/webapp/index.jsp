<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Index.jsp page</title>

     <!-- Including external css -->
     <link rel="stylesheet" href="<%= request.getContextPath() %>/css/index.css"/>
</head>
<body>	
	<%@ include file="menu.jsp" %>	
	<div class="container"><h1>Hello I am home page</h1>
		<form action="<%=application.getContextPath()%>/third" method="post">
		<input  name="message" type="text" placeholder="Enter Name Here"></input>
		<br>
		<button type="submit">Submit</button>
		</form> 
	</div>
	<script src="<%=application.getContextPath()%>/javascript/index.js"></script>
</body>
</html>