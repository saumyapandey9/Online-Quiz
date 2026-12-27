<%@ page contentType="text/html; charset=UTF-8" import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Online Quiz</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<%
    String name = (String) session.getAttribute("name");
    name = name.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    int score = (Integer) session.getAttribute("score");
    int total = ((List<?>) session.getAttribute("questions")).size();
%>
<div class="box">
    <h1>Well done, <%= name %>!</h1>
    <p class="score"><%= score %> / <%= total %></p>
    <a href="index.jsp">Take the quiz again</a>
</div>
</body>
</html>
