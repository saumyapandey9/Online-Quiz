<%@ page contentType="text/html; charset=UTF-8" import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Online Quiz</title>
    <link rel="stylesheet" href="style.css">
</head>
<body class="app">
<% String active = "topics"; %>
<%@ include file="sidebar.jspf" %>
<main>
    <% String[] stats = (String[]) request.getAttribute("stats"); %>
    <h1>Hello, <%= session.getAttribute("name") %></h1>
    <p class="hint">Pick a topic to begin. The timer starts as soon as you do.</p>
    <% if (request.getParameter("timeup") != null) { %>
        <p class="msg error">Time's up! That attempt was not saved.</p>
    <% } %>
    <div class="row">
        <div class="stat">Attempts<b><%= stats[0] %></b></div>
        <div class="stat">Best score<b><%= stats[1] %></b></div>
        <div class="stat">Rank by best score<b><%= stats[2] %></b></div>
    </div>
    <div class="row">
    <% for (String topic : (List<String>) request.getAttribute("topics")) { %>
        <div class="topic">
            <h2><%= topic %></h2>
            <p>10 questions &middot; 5 minutes</p>
            <a class="btn" href="quiz?topic=<%= java.net.URLEncoder.encode(topic, "UTF-8") %>">Start</a>
        </div>
    <% } %>
    </div>
</main>
</body>
</html>
