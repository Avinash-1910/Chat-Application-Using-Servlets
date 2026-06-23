<%@ page session="true" %>

<!DOCTYPE html>
<html>
<head>

    <title>Chat Room</title>

    <link rel="stylesheet" href="style.css">

    <script src="script.js"></script>

</head>

<body>

<h3>
    Welcome,
    <%= session.getAttribute("user") %>
</h3>

<div id="chatBox"></div>

<div class="inputArea">

    <input type="text"
           id="msg"
           placeholder="Type a message...">

    <button onclick="sendMessage()">
        Send
    </button>

</div>

<script>
    setInterval(loadMessages, 2000);
</script>

</body>
</html>