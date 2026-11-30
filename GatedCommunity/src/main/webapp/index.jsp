<html>
<head>
<title>Login page</title>
</head>

<body>
<h2>Gated Community</h2>

<form  action="flm/login" method="post">
	
	<lable for="name">name : </lable>
	<input type="text" name="name" placeholder="Enter name"></input> <br><br>
	
	<lable for="password">Password : </lable>
	<input type="password" name="password" placeholder="Enter password"></input>
	
	<p>Not a exisiting user <a href="flm/register">register</a> </p>
	
	<input type="submit" value="Login"></input>
	
</form>
</body>
</html>
