package chatbot.Agents.tools;

import org.springframework.stereotype.Component;

import chatbot.Agents.Model.ToolResult;

@Component 
public class WebSearchTool implements AgentTool {

    @Override
    public String getToolName() {
        return "web_search";
    }

    @Override
    public ToolResult execute(String input) {

        try {

            // Temporary implementation.
            // We will connect a real search API next.

            String searchQuery = input;

            String result = "Search requested for: " + searchQuery;

            return new ToolResult(
                "web_search",
                true,
                result,
                null
            );

        } catch (Exception e) {

            return new ToolResult(
                "web_search",
                false,
                null,
                e.getMessage()
            );
        }
    }
}

