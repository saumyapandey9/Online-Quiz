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
<% String active = ""; %>
<%@ include file="sidebar.jspf" %>
<%
    String name = (String) session.getAttribute("name");
    name = name.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    int score = (Integer) session.getAttribute("score");
    int total = ((List<?>) session.getAttribute("questions")).size();
%>
<main><div class="box narrow">
    <div class="badge">&#127942;</div>
    <p class="hint"><%= session.getAttribute("topic") %></p>
    <h1>Well done, <%= name %>!</h1>
    <p class="score"><%= score %> / <%= total %></p>
    <p class="hint"><%= score * 10 >= total * 8 ? "Excellent work!" : score * 2 >= total ? "Good job, keep it up!" : "Keep practising, you will improve!" %></p>
    <p><a class="btn" href="topics">Try again</a> <a class="btn light" href="logout">Logout</a></p>
</div></main>
</body>
</html>
