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
<% String active = "history"; %>
<%@ include file="sidebar.jspf" %>
<main><div class="panel">
    <h1>My scores</h1>
    <p class="hint">Your attempts, newest first</p>
    <% List<String[]> rows = (List<String[]>) request.getAttribute("rows");
       if (rows.isEmpty()) { %>
        <p class="tip">No attempts yet.</p>
    <% } else { %>
        <table>
            <tr><th>Date</th><th>Topic</th><th>Score</th></tr>
        <% int rank = 1; for (String[] row : rows) { %>
            <tr><td><%= row[0] %></td><td><%= row[1] %></td><td><%= row[2] %></td></tr>
        <% } %>
        </table>
    <% } %>
</div></main>
</body>
</html>
