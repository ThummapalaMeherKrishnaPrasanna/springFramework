<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Resident DashBoard</title>
</head>
<body>
<h2> Welcome, ${name}</h2>

<p>If you have any quries then rise a compalint</p>
<a href="${pageContext.request.contextPath}/flm/complaints?name=${name}&id=${id}">Rise complaint</a> </br> </br>

<form action="${pageContext.request.contextPath}/flm/viewcompalints">
	<button type="submit">View Complaints</button>
</form>

</br> 

<form action="${pageContext.request.contextPath}/flm/solvedcomplaints">
	<button type="submit">Solved Complaints</button>
</form>


</body>
</html>