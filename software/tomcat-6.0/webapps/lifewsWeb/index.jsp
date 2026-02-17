<html>
<body>
<%
	try{
		getServletContext().getRequestDispatcher("/services").forward(request, response);
	}catch (Exception e){

	}
%>
</body>
</html>	