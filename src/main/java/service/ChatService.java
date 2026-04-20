package service;

import dao.MessageDAO;
import model.Message;

public class ChatService {
    private MessageDAO messageDAO = new MessageDAO();
    private AIService aiService = new AIService();

    public String processChat(int userId, String userMessage) {
        // 1. Check DB for keywords
        String dbResponse = null;
        String[] words = userMessage.toLowerCase().split("\\s+");
        for (String word : words) {
            dbResponse = messageDAO.findIntentResponse(word);
            if (dbResponse != null) break;
        }

        String finalResponse;
        if (dbResponse != null) {
            finalResponse = dbResponse;
        } else {
            // 2. Call AI if not found in DB
            finalResponse = aiService.getAIResponse(userMessage);
            if (finalResponse == null) {
                finalResponse = "I'm sorry, I'm having trouble connecting to my brain right now. Can you try again later?";
                messageDAO.logFallback(userMessage);
            }
        }

        // 3. Save to DB
        Message msg = new Message(userId, userMessage, finalResponse);
        messageDAO.saveMessage(msg);

        return finalResponse;
    }
}
