<html>
<head>
<title>Title</title>
</head>
<body>
	Welcome to SpringBoot Demo Project
</body>
<!---
<form action="add">
	Enter 1st number: <input type="text" name="num1"><br>
	Enter 2st number: <input type="text" name="num2"><br>
	<input type="submit">
</form>  -->

<form action="addAlien" method="post">
	Enter your id: <input type="text" name="id"><br>
	Enter your name: <input type="text" name="name"><br>
	<input type="submit">
</form>

<hr>

<form action="getAlien" method="get">
	Enter your id: <input type="text" name="id"><br>
	<input type="submit">
</form>
	
<hr>

<form action="getAlienByName" method="get">
	Enter your Name: <input type="text" name="name"><br>
	<input type="submit">
</form>


<hr>

<form action="getAliens" method="get">
	Fetch all Aliens
	<input type="submit">
</form>
	
<html>