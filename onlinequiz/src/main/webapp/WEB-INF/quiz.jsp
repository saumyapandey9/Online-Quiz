<%@ page contentType="text/html; charset=UTF-8" import="java.util.List, quiz.Question" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Online Quiz</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="box">
    <p><a href="logout">Logout</a></p>
    <h1>Answer all questions</h1>
    <form action="result" method="post">
    <%
        List<Question> questions = (List<Question>) session.getAttribute("questions");
        int number = 1;
        for (Question q : questions) {
    %>
        <fieldset>
            <legend><%= number++ %>. <%= q.getText() %></legend>
            <% for (int i = 0; i < q.getOptions().length; i++) { %>
                <label>
                    <input type="radio" name="q<%= q.getId() %>" value="<%= i + 1 %>" required>
                    <%= q.getOptions()[i] %>
                </label>
            <% } %>
        </fieldset>
    <% } %>
        <button type="submit">Submit</button>
    </form>
</div>
</body>
</html>
