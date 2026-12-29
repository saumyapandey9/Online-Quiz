<%@ page contentType="text/html; charset=UTF-8" import="java.util.List, quiz.Question" %>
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
<%
    List<Question> questions = (List<Question>) session.getAttribute("questions");
%>
<main>
    <h1><%= session.getAttribute("topic") %> Quiz</h1>
    <p class="hint">Choose one answer for each question. 1 mark each, no negative marking.</p>
    <form action="result" method="post" class="quiz">
        <div>
        <%
            int number = 1;
            for (Question q : questions) {
        %>
            <fieldset id="q<%= number %>no">
                <legend><%= number++ %>. <%= q.getText() %></legend>
                <% for (int i = 0; i < q.getOptions().length; i++) { %>
                    <label>
                        <input type="radio" name="q<%= q.getId() %>" value="<%= i + 1 %>" required>
                        <%= q.getOptions()[i] %>
                    </label>
                <% } %>
            </fieldset>
        <% } %>
        </div>
        <div class="side">
            Time left
            <div id="time">--:--</div>
            <p class="small">Jump to a question</p>
            <% for (int i = 1; i <= questions.size(); i++) { %>
                <a class="dot" href="#q<%= i %>no"><%= i %></a>
            <% } %>
            <button type="submit">Submit answers</button>
            <p class="small">Submits automatically when time ends.</p>
        </div>
    </form>
</main>
<script>
    let left = Math.max(0, Number("${secondsLeft}"));
    function tick() {
        document.getElementById("time").textContent =
            Math.floor(left / 60) + ":" + String(left % 60).padStart(2, "0");
        if (left <= 0) {
            clearInterval(timer);
            document.forms[0].submit();
        }
        left--;
    }
    const timer = setInterval(tick, 1000);
    tick();
</script>
</body>
</html>
