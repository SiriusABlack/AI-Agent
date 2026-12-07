
package chatbot.Agents.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class LLMService {

    private static final Logger logger =
            LoggerFactory.getLogger(LLMService.class);

    private final ChatClient chatClient;

    public LLMService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String generateResponse(String prompt) {

        try {
            logger.info("Sending request to Gemini...");

            String response = chatClient.prompt()
                    .user(prompt)
                    .call()
                    .content();

            if (response == null || response.isBlank()) {
                throw new RuntimeException(
                        "Gemini returned an empty response"
                );
            }

            logger.info("Gemini response received successfully.");

            return response;

        } catch (Exception e) {

            logger.error("Gemini API request failed:", e);

            throw new RuntimeException(
                    "Gemini API call failed: " + e.getMessage(), e
            );
        }
    }
}
