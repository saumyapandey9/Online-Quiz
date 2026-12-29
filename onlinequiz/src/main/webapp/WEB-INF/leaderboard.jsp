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
<% String active = "leaderboard"; %>
<%@ include file="sidebar.jspf" %>
<main><div class="panel">
    <h1>Leaderboard</h1>
    <p class="hint">Best score of each student in each topic</p>
    <% List<String[]> rows = (List<String[]>) request.getAttribute("rows");
       if (rows.isEmpty()) { %>
        <p class="tip">No scores yet.</p>
    <% } else { %>
        <table>
            <tr><th>Rank</th><th>Student</th><th>Topic</th><th>Score</th></tr>
        <% int rank = 1; for (String[] row : rows) { %>
            <tr><td><%= rank++ %></td><td><%= row[0].replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;") %></td><td><%= row[1] %></td><td><%= row[2] %></td></tr>
        <% } %>
        </table>
    <% } %>
</div></main>
</body>
</html>
