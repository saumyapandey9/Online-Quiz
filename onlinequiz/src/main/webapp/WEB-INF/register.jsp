<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Online Quiz</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="box narrow">
    <div class="badge">&#9997;</div>
    <h1>Create your account</h1>
    <p class="hint">It takes less than a minute</p>
    <% if (request.getAttribute("error") != null) { %>
        <p class="msg error"><%= request.getAttribute("error") %></p>
    <% } %>
    <form action="register" method="post">
        <p><input type="text" name="username" placeholder="Username" maxlength="30" required></p>
        <p><input type="password" name="password" placeholder="Password" required></p>
        <p class="small">Username: 3 to 30 letters, numbers or _<br>Password: at least 4 characters</p>
        <button type="submit">Create account</button>
    </form>
    <p class="hint">Already registered? <a href="login">Log in</a></p>
</div>
</body>
</html>
