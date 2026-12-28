<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Online Quiz</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="box">
    <h1>Register</h1>
    <% if (request.getAttribute("error") != null) { %>
        <p style="color:red"><%= request.getAttribute("error") %></p>
    <% } %>
    <form action="register" method="post">
        <p><input type="text" name="username" placeholder="Username" maxlength="30" required></p>
        <p><input type="password" name="password" placeholder="Password" required></p>
        <button type="submit">Create account</button>
    </form>
    <p><a href="login">Back to login</a></p>
</div>
</body>
</html>
