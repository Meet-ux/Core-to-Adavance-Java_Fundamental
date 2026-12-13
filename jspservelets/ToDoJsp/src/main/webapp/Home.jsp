<%@ page language="java"
         contentType="text/html; charset=ISO-8859-1"
         pageEncoding="ISO-8859-1"
         import="java.util.Date" %>

<%@ include file="header.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>JSP Full Demo</title>
</head>

<body>

<h2>JSP Directives + Implicit Objects Demo</h2>

<%
    // ===== Using implicit objects =====

    // 1. request
    String user = request.getParameter("name");
    if(user == null) user = "Guest";

    // 2. session
    session.setAttribute("username", user);

    // 3. application
    application.setAttribute("appName", "Demo JSP App");

    // 4. response
    response.setContentType("text/html");

    // 5. config
    String servletName = config.getServletName();

    // 6. pageContext
    pageContext.setAttribute("today", new Date());

    // 7. out
    out.println("<h3>Hello " + user + "</h3>");
%>

<hr>

<h3>Values from Implicit Objects:</h3>

Username from session: <%= session.getAttribute("username") %> <br>
Application Name: <%= application.getAttribute("appName") %> <br>
Servlet Name (config): <%= servletName %> <br>
Today Date (pageContext): <%= pageContext.getAttribute("today") %> <br>

<hr>

<h3>Simple Loop (Without JSTL)</h3>

<%
    for(int i = 1; i <= 5; i++){
%>
        Count: <%= i %> <br>
<%
    }
%>

</body>
</html>
