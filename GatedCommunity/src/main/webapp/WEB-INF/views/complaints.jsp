<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Complaints</title>
</head>
<body>

	<h1>Rise Complaint</h1>
	
	<form action="${pageContext.request.contextPath}/flm/addComplaint" method="post">
	
	<label for="id">ID:</label>
	<input type="text" name="Resisdentid" value="${id}" type="hidden"></input> <br><br>
	
	<label for="id">user id: </label>
	<input type="number" name="id" value="${sessionScope.id}" type="hidden"></input>  <br><br>
	
    <label for="name">Name:</label>
    <input type="text" name="name" value="${name}" placeholder="Name" readonly>
    <br><br>

    <label for="title">Title Issue:</label>
    <select name="title" required>
    		<option value="">Select Issue</option>
      	<option value="Eletronics">Eletronics</option>
    		<option value="Water">Water</option>
    		<option value="Electrical">Electrical</option>
    		<option value="Wood">Wood</option>
    		<option value="Other">Other</option>
    </select>
    <br><br>

    <label for="floor">Floor:</label>
    <input type="number" id="floor" value="${sessionScope.floor}" name="floor" placeholder="Floor" readonly>
    <br><br>

    <label for="floorno">Floor No:</label>
    <input type="number" id="floorno" value="${sessionScope.flatno}" name="flatno" placeholder="Floor No" readonly>
    <br><br>

    <label for="description">Description:</label>
    <textarea id="description" name="description" placeholder="Description" required></textarea>
    <br><br>

    <input type="submit" value="Submit Complaint">

</form>
	
</body>
</html>