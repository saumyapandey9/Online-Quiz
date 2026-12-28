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
    <h1>Login</h1>
    <% if (request.getAttribute("error") != null) { %>
        <p style="color:red"><%= request.getAttribute("error") %></p>
    <% } %>
    <% if (request.getParameter("registered") != null) { %>
        <p style="color:green">Account created. Please log in.</p>
    <% } %>
    <% String remembered = (String) request.getAttribute("remembered"); %>
    <form action="login" method="post">
        <p><input type="text" name="username" placeholder="Username"
                  value="<%= remembered == null ? "" : remembered %>" required></p>
        <p><input type="password" name="password" placeholder="Password" required></p>
        <p><label><input type="checkbox" name="remember"
                  <%= remembered == null ? "" : "checked" %>> Remember me</label></p>
        <button type="submit">Login</button>
    </form>
    <p>New here? <a href="register">Register</a></p>
</div>
</body>
</html>
