package controller;

import dao.MessageDAO;
import model.Message;
import model.User;
import service.ChatService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "ChatServlet", urlPatterns = {"/chat"})
public class ChatServlet extends HttpServlet {
    private ChatService chatService = new ChatService();
    private MessageDAO messageDAO = new MessageDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("jsp/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        List<Message> history = messageDAO.getChatHistory(user.getId());
        request.setAttribute("history", history);
        request.getRequestDispatcher("jsp/chat.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        User user = (User) session.getAttribute("user");
        String userMessage = request.getParameter("message");

        if (userMessage != null && !userMessage.trim().isEmpty()) {
            String aiResponse = chatService.processChat(user.getId(), userMessage);
            
            // Return JSON for AJAX request manually
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            
            // Escape double quotes for JSON
            String escapedResponse = aiResponse.replace("\"", "\\\"");
            String json = "{\"response\": \"" + escapedResponse + "\"}";
            
            response.getWriter().write(json);
        }
    }
}
