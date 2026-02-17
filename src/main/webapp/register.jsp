<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration</title>
</head>
<body>
    <h2>Registration Page</h2>

    <!-- Form submits to RegisterServlet -->
    <form action="register" method="post">
        Username: <input type="text" name="username" required /> <br/><br/>
        Password: <input type="password" name="password" required /> <br/><br/>
        Mobile: <input type="text" name="mobile" required /> <br/><br/>
        Email: <input type="email" name="email" required /> <br/><br/>

        <button type="submit">Submit</button>
    </form>

    <br/>
    <a href="list">View Saved Users (Select)</a>
</body>
</html>
		