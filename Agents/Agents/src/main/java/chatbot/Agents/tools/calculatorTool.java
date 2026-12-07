package chatbot.Agents.tools;

import org.springframework.stereotype.Component;

import chatbot.Agents.Model.ToolResult;

@Component
public class calculatorTool implements AgentTool {

    @Override
    public String getToolName() {
        return "calculator";
    }

    @Override
    public ToolResult execute(String input) {

        try {
            double number = Double.parseDouble(input);

            return new ToolResult(
                "calculator",
                true,
                String.valueOf(number),
                null
            );

        } catch (NumberFormatException e) {

            return new ToolResult(
                "calculator",
                false,
                null,
                "Invalid numeric input: " + input
            );
        }
    }
}

