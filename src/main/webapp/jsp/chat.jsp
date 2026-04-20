<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Chat - College Chatbot</title>
    <link rel="stylesheet" href="css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <div class="chat-window">
        <div class="chat-header">
            <div>
                <strong>College Bot</strong>
                <div style="font-size: 10px; opacity: 0.8;">Online</div>
            </div>
            <div>
                <span style="margin-right: 15px;">Welcome, ${sessionScope.user.name}</span>
                <a href="logout" style="color: white; text-decoration: none;"><i class="fas fa-sign-out-alt"></i></a>
            </div>
        </div>

        <div class="chat-messages" id="chat-messages">
            <c:forEach var="msg" items="${history}">
                <div class="message user">
                    <div class="content">${msg.message}</div>
                    <span class="time"><fmt:formatDate value="${msg.timestamp}" pattern="HH:mm" /></span>
                </div>
                <div class="message bot">
                    <div class="content">${msg.response}</div>
                    <span class="time"><fmt:formatDate value="${msg.timestamp}" pattern="HH:mm" /></span>
                </div>
            </c:forEach>
        </div>

        <div id="typing-indicator" class="typing">Bot is typing...</div>

        <form class="chat-input-area" id="chat-form">
            <input type="text" id="message-input" placeholder="Type a message" autocomplete="off" required>
            <button type="submit" class="send-btn">
                <i class="fas fa-paper-plane"></i>
            </button>
        </form>
    </div>

    <script src="js/chat.js"></script>
</body>
</html>
