<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="javax.servlet.http.Cookie" %>
    <%Cookie[]c=request.getCookies();
	  String email= c[0].getValue();
	 response.setContentType("text/html");
	 %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>welcome to the user info</h1>
<%=email %>
</body>
</html>