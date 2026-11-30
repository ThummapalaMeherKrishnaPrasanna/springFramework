<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import = "java.util.List" %>
<%@ page import = "com.flm.model.Complaint" %>   
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
	<title>Solved complaints</title>
</head>
<body>
	<h1>This complaints are solved</h1>
	
	<table border="1">
		<tr>
			<th>User Id</th>
			<th>Name</th>
			<th>Floor</th>
			<th>Flat No</th>
			<th>Issue</th>
			<th>Description</th>
			<th>Status</th>
		</tr>
		
		<%
		 List<Complaint> complaints = (List<Complaint>) request.getAttribute("complaintsSolvedList");
		
		for(Complaint comp : complaints){
		
		%>
		
			
		<tr>
		    <td><%= comp.getUserId() %></td>
			<td><%= comp.getName() %></td>
			<td><%= comp.getFloor() %></td>
			<td><%= comp.getFlatNo() %></td>
			<td><%= comp.getTitleIssue() %></td>
			<td><%= comp.getDescription() %></td>
			<td><%= comp.getStatus() %></td>
		</tr>
		
		<% }  %>	
</body>
</html>