<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Register Page</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f4; }
        .register-container {
            width: 350px; margin: 100px auto; padding: 20px;
            background: #fff; border: 1px solid #ccc; border-radius: 5px;
        }
        .register-container h2 { text-align: center; }
        .register-container input[type=text],
        .register-container input[type=password],
        .register-container input[type=email] {
            width: 100%; padding: 10px; margin: 5px 0;
            border: 1px solid #ccc; border-radius: 3px;
        }
        .register-container input[type=submit] {
            width: 100%; padding: 10px; background: #007bff; color: #fff;
            border: none; border-radius: 3px; cursor: pointer;
        }
        .register-container input[type=submit]:hover {
            background: #0056b3;
        }
    </style>
</head>
<body>
    <div class="register-container">
        <h2>Register</h2>

        <form action="/ragisters">
            <label for="name">Name:</label>
            <input type="text" name="username" id="name" required>

            <label for="email">Email:</label>
            <input type="email" name="gmail" id="email" required>

            <label for="password">Password:</label>
            <input type="password" name="psw" id="password" required>

            <input type="submit" value="Register">


        </form>
    </div>
     <a href="/">login</a>
</body>
</html>