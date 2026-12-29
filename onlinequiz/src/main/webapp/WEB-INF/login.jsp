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
    <div class="badge">&#127891;</div>
    <h1>Welcome back</h1>
    <p class="hint">Log in to take the General Knowledge quiz</p>
    <% if (request.getAttribute("error") != null) { %>
        <p class="msg error"><%= request.getAttribute("error") %></p>
    <% } %>
    <% if (request.getParameter("registered") != null) { %>
        <p class="msg success">Account created. Please log in.</p>
    <% } %>
    <% String remembered = (String) request.getAttribute("remembered"); %>
    <form action="login" method="post">
        <p><input type="text" name="username" placeholder="Username"
                  value="<%= remembered == null ? "" : remembered %>" required></p>
        <p><input type="password" name="password" placeholder="Password" required></p>
        <p><label><input type="checkbox" name="remember"
                  <%= remembered == null ? "" : "checked" %>> Remember me</label></p>
        <button type="submit">Log in</button>
    </form>
    <p class="hint">New here? <a href="register">Create an account</a></p>
</div>
</body>
</html>
