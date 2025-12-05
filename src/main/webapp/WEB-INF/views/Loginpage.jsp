<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login Page</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f4; }
        .login-container {
            width: 300px; margin: 100px auto; padding: 20px;
            background: #fff; border: 1px solid #ccc; border-radius: 5px;
        }
        .login-container h2 { text-align: center; }
        .login-container input[type=text],
        .login-container input[type=password] {
            width: 100%; padding: 10px; margin: 5px 0; border: 1px solid #ccc;
            border-radius: 3px;
        }
        .login-container input[type=submit] {
            width: 100%; padding: 10px; background: #28a745; color: #fff;
            border: none; border-radius: 3px; cursor: pointer;
        }
        .login-container input[type=submit]:hover {
            background: #218838;
        }
    </style>
</head>
<body>
    <div class="login-container">
        <h2>Login</h2>

        <form action="/login" >
            <label for="email">Email:</label>
            <input type="text" name="userEmail" id="username" required>

            <label for="password">Password:</label>
            <input type="password" name="userpassword" id="password" required>

            <input type="submit" value="Login">

 </form>
    </div>

     <a href="/ragistration">login</a>
</body>
</html>