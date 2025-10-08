<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor='yellow'>

		<% 
		int n = Integer.parseInt(request.getParameter("number"));
		int sq = n * n;
		out.print("Square of");
		%>
		<%=n %> is 
		<%=sq%> 
		
</body>
</html>