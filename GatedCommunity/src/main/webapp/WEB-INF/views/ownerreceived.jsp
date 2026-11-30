<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import = "java.util.List" %>
<%@ page import = "com.flm.model.Complaint" %>  
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All complaints</title>
</head>
<body>
<table border="1">
		<tr>
			<th>User Id</th>
			<th>Complaint Id</th>
			<th>Name</th>
			<th>Floor</th>
			<th>Flat No</th>
			<th>Issue</th>
			<th>Description</th>
			<th>Status</th>
			<th>Action</th>
		</tr>
		
		<%
			
		List<Complaint> complaints = (List<Complaint>) request.getAttribute("complaintsList");
		
		for(Complaint comp : complaints){
		
		%>
		
			<tr>
		    <td><%= comp.getUserId() %></td>
		    <td><%= comp.getId() %></td>
			<td><%= comp.getName() %></td>
			<td><%= comp.getFloor() %></td>
			<td><%= comp.getFlatNo() %></td>
			<td><%= comp.getTitleIssue() %></td>
			<td><%= comp.getDescription() %></td>
			<td><%= comp.getStatus() %></td>
			<td><a href="${pageContext.request.contextPath}/flm/update/<%= comp.getId()%>/<%= comp.getName() %>">Update</a></td>
		</tr>
		
		<% }  %>	
</body>
</html>