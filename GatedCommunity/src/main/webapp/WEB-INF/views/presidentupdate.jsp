<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>President update status</title>
</head>
<body>

   <%--  <h2>${id}</h2> --%>
   
    </br></br>
	<form action="${pageContext.request.contextPath}/flm/updatestatus/${id}/${name}">
		<select name="status">
			<option value="">Select Resident status</option>
		    <option value="Solved">Solved</option>
		    <option value="Progess">Progress</option>
		    <option value="Pending">Pending</option>
		</select>
		<button type="submit">Update complaint</button>
	</form>
</body>
</html>