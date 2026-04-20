package service;

import util.Config;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class AIService {

    public String getAIResponse(String userMessage) {

        String apiKey = "api key";
        String endpoint ="https://generativelanguage.googleapis.com/v1/models/gemini-1.5-flash:generateContent";

        try {
            URL url = new URL(endpoint + "?key=" + apiKey);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            conn.setConnectTimeout(10000);
            conn.setReadTimeout(10000);

            String escapedMessage = userMessage
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n");

            String jsonInput = "{ \"contents\": [ { \"parts\": [ { \"text\": \"You are a helpful college assistant. Answer clearly: "
                    + escapedMessage + "\" } ] } ] }";

            try (OutputStream os = conn.getOutputStream()) {
                os.write(jsonInput.getBytes(StandardCharsets.UTF_8));
            }

            int status = conn.getResponseCode();

            InputStream stream = (status == 200)
                    ? conn.getInputStream()
                    : conn.getErrorStream();

            String response = readStream(stream);

            if (status != 200) {
                System.out.println("Gemini API Error: " + response);
                return null;
            }

            return extractText(response);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private String readStream(InputStream stream) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
        StringBuilder result = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            result.append(line);
        }
        return result.toString();
    }

    private String extractText(String json) {
        try {
            // Properly find first candidate text block
            int index = json.indexOf("\"text\":");
            if (index == -1) return "No response from AI.";

            int start = json.indexOf("\"", index + 7) + 1;
            int end = json.indexOf("\"", start);

            String text = json.substring(start, end);

            return text
                    .replace("\\n", "\n")
                    .replace("\\\"", "\"");

        } catch (Exception e) {
            return "Error extracting AI response.";
        }
    }
}