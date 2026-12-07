package chatbot.Agents.Handler;

import org.springframework.stereotype.Component;

import chatbot.Agents.Model.ToolResult;

@Component 
public class ErrorHandler {

    public boolean shouldRetry(ToolResult result, int attempt) {

        // Maximum 3 attempts
        if (result == null) {
            return attempt < 3;
        }

        if (!result.isSuccess() && attempt < 3) {
            return true;
        }

        return false;
    }

    public String getErrorMessage(ToolResult result) {

        if (result == null) {
            return "Tool returned a null result.";
        }

        return result.getErrorMessage();
    }
}

