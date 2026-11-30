<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="register" method="post">
		
		<lable for="name">Name : </lable>
		<input type="text" name="name" placeholder="Enter Name"></input> <br><br>
		
		<lable for="password">Password : </lable>
		<input type="text" name="password" placeholder="Enter Password"></input>	<br><br>
		
		<lable for="phone">Phone : </lable>
		<input type="number" name="phone" placeholder="Enter Phone"></input> <br><br>
		
		<lable for="age">Age : </lable>
		<input type="number" name="age" placeholder="Enter Age"></input> <br><br>
		
		<lable for="gender">Gender : </lable>
		<input type="text" name="gender" placeholder="Enter Gender"></input> <br><br>
		
		<lable for="floor">Floor : </lable>
		<input type="number" name="floor" placeholder="Enter floor"></input> <br><br>
		
		
		<lable for="flatno">Flat No : </lable>
		<input type="number" name="flatno" placeholder="Enter Flat no"></input> <br><br>
		
		<label>President:</label>
		<input type="radio" name="president" value="Yes"> Yes
		<input type="radio" name="president" value="No"> No
		
		<br><br>
		
		<label>Resident:</label>
		<input type="radio" name="resident" value="Yes"> Yes
		<input type="radio" name="resident" value="No"> No
		
		<br><br>
		
		
		<input type="submit" value="Register"></input>
	</form>
</body>
</html>